import React, { useState, useEffect } from 'react';
import {
  Box,
  Button,
  Card,
  CardContent,
  Container,
  FormControl,
  InputLabel,
  Select,
  MenuItem,
  Typography,
  Chip,
  Grid,
  List,
  ListItem,
  ListItemText,
  Checkbox,
  Paper,
} from '@mui/material';
import { PlayArrow } from '@mui/icons-material';
import { templateApi, productApi } from '../services/api';

const DocumentGeneration = () => {
  const [templates, setTemplates] = useState([]);
  const [products, setProducts] = useState([]);
  const [selectedTemplate, setSelectedTemplate] = useState('');
  const [selectedProducts, setSelectedProducts] = useState([]);

  useEffect(() => {
    loadData();
  }, []);

  const loadData = async () => {
    try {
      const [templatesRes, productsRes] = await Promise.all([
        templateApi.getAll(),
        productApi.getAll(),
      ]);
      setTemplates(templatesRes.data);
      setProducts(productsRes.data);
    } catch (error) {
      console.error('Error loading data:', error);
    }
  };

  const handleToggleProduct = (productId) => {
    setSelectedProducts((prev) =>
      prev.includes(productId)
        ? prev.filter((id) => id !== productId)
        : [...prev, productId]
    );
  };

  const handleSelectAll = () => {
    if (selectedProducts.length === products.length) {
      setSelectedProducts([]);
    } else {
      setSelectedProducts(products.map((p) => p.id));
    }
  };

  const handleGenerate = async () => {
    if (!selectedTemplate || selectedProducts.length === 0) {
      alert('Please select a template and at least one product');
      return;
    }

    const confirmed = window.confirm(
      `Generate ${selectedProducts.length} documents using template "${
        templates.find((t) => t.id === selectedTemplate)?.name
      }"?\n\nThis will create an approval workflow.`
    );

    if (confirmed) {
      alert('Generation request submitted! (Backend implementation pending)');
      // TODO: Call generation API
    }
  };

  return (
    <Container maxWidth="lg">
      <Typography variant="h4" component="h1" gutterBottom>
        Mass Document Generation
      </Typography>

      <Grid container spacing={3}>
        <Grid item xs={12} md={6}>
          <Paper sx={{ p: 3 }}>
            <Typography variant="h6" gutterBottom>
              1. Select Template
            </Typography>
            <FormControl fullWidth>
              <InputLabel>Template</InputLabel>
              <Select
                value={selectedTemplate}
                label="Template"
                onChange={(e) => setSelectedTemplate(e.target.value)}
              >
                {templates.map((template) => (
                  <MenuItem key={template.id} value={template.id}>
                    {template.name} ({template.type})
                  </MenuItem>
                ))}
              </Select>
            </FormControl>

            {selectedTemplate && (
              <Box sx={{ mt: 2 }}>
                <Typography variant="body2" color="text.secondary">
                  {templates.find((t) => t.id === selectedTemplate)?.description}
                </Typography>
                <Box sx={{ mt: 1 }}>
                  <Chip
                    label={`${
                      templates.find((t) => t.id === selectedTemplate)?.blocks
                        ?.length || 0
                    } blocks`}
                    size="small"
                  />
                </Box>
              </Box>
            )}
          </Paper>

          <Paper sx={{ p: 3, mt: 3 }}>
            <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', mb: 2 }}>
              <Typography variant="h6">2. Select Products</Typography>
              <Button size="small" onClick={handleSelectAll}>
                {selectedProducts.length === products.length ? 'Deselect All' : 'Select All'}
              </Button>
            </Box>
            
            <List sx={{ maxHeight: 400, overflow: 'auto' }}>
              {products.map((product) => (
                <ListItem
                  key={product.id}
                  dense
                  button
                  onClick={() => handleToggleProduct(product.id)}
                >
                  <Checkbox
                    edge="start"
                    checked={selectedProducts.includes(product.id)}
                    tabIndex={-1}
                    disableRipple
                  />
                  <ListItemText
                    primary={product.name}
                    secondary={`CAS: ${product.casNumber} | ${product.category}`}
                  />
                </ListItem>
              ))}
            </List>
          </Paper>
        </Grid>

        <Grid item xs={12} md={6}>
          <Paper sx={{ p: 3 }}>
            <Typography variant="h6" gutterBottom>
              Generation Summary
            </Typography>
            
            <Box sx={{ my: 3 }}>
              <Typography variant="body2" color="text.secondary" gutterBottom>
                Template:
              </Typography>
              <Typography variant="body1" gutterBottom>
                {selectedTemplate
                  ? templates.find((t) => t.id === selectedTemplate)?.name
                  : 'Not selected'}
              </Typography>

              <Typography variant="body2" color="text.secondary" gutterBottom sx={{ mt: 2 }}>
                Products:
              </Typography>
              <Typography variant="body1" gutterBottom>
                {selectedProducts.length} selected
              </Typography>

              <Typography variant="body2" color="text.secondary" gutterBottom sx={{ mt: 2 }}>
                Total documents to generate:
              </Typography>
              <Typography variant="h4" color="primary">
                {selectedProducts.length}
              </Typography>
            </Box>

            <Card sx={{ bgcolor: 'info.lighter', mt: 3 }}>
              <CardContent>
                <Typography variant="body2" gutterBottom>
                  <strong>Approval Process:</strong>
                </Typography>
                <Typography variant="body2" color="text.secondary">
                  This generation will require approval before execution:
                </Typography>
                <List dense>
                  <ListItem>
                    <ListItemText primary="1. Supervisor Review" />
                  </ListItem>
                  <ListItem>
                    <ListItemText primary="2. Quality Manager Approval" />
                  </ListItem>
                </List>
              </CardContent>
            </Card>

            <Button
              variant="contained"
              size="large"
              fullWidth
              startIcon={<PlayArrow />}
              onClick={handleGenerate}
              disabled={!selectedTemplate || selectedProducts.length === 0}
              sx={{ mt: 3 }}
            >
              Submit for Approval
            </Button>
          </Paper>
        </Grid>
      </Grid>
    </Container>
  );
};

export default DocumentGeneration;
