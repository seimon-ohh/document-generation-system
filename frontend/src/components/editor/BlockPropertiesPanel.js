import React, { useState, useEffect } from 'react';
import {
  Paper,
  Typography,
  TextField,
  FormControl,
  InputLabel,
  Select,
  MenuItem,
  FormControlLabel,
  Switch,
  Box,
  Divider,
} from '@mui/material';

const BlockPropertiesPanel = ({ block, onUpdate }) => {
  const [localBlock, setLocalBlock] = useState(null);

  useEffect(() => {
    setLocalBlock(block);
  }, [block]);

  const handleChange = (field, value) => {
    const updated = { ...localBlock, [field]: value };
    setLocalBlock(updated);
    onUpdate({ [field]: value });
  };

  if (!localBlock) {
    return (
      <Paper sx={{ p: 2, height: '100%' }}>
        <Typography variant="body2" color="text.secondary">
          Select a block to edit its properties
        </Typography>
      </Paper>
    );
  }

  return (
    <Paper sx={{ p: 2, height: '100%', overflow: 'auto' }}>
      <Typography variant="h6" gutterBottom>
        Block Properties
      </Typography>
      
      <Box sx={{ display: 'flex', flexDirection: 'column', gap: 2 }}>
        <TextField
          fullWidth
          label="Block Type"
          value={localBlock.type}
          disabled
          size="small"
        />

        {/* Content field for text-based blocks */}
        {['TEXT', 'HEADING'].includes(localBlock.type) && (
          <TextField
            fullWidth
            label="Content"
            value={localBlock.content || ''}
            onChange={(e) => handleChange('content', e.target.value)}
            multiline
            rows={4}
            size="small"
          />
        )}

        {/* Data binding for data blocks */}
        {['DATA_FIELD', 'DATA_TABLE', 'DATA_LIST'].includes(localBlock.type) && (
          <>
            <TextField
              fullWidth
              label="Data Binding"
              value={localBlock.dataBinding || ''}
              onChange={(e) => handleChange('dataBinding', e.target.value)}
              size="small"
              placeholder="e.g., product.name"
              helperText="Path to data field in PIM system"
            />
            <Typography variant="caption" color="text.secondary">
              Available fields: product.name, product.casNumber, product.description,
              product.safetyInfo, product.hazardStatements
            </Typography>
          </>
        )}

        <Divider />

        <Typography variant="subtitle2">Styling</Typography>

        {['TEXT', 'HEADING', 'DATA_FIELD'].includes(localBlock.type) && (
          <>
            <FormControl fullWidth size="small">
              <InputLabel>Font Size</InputLabel>
              <Select
                value={JSON.parse(localBlock.styling || '{}').fontSize || 12}
                label="Font Size"
                onChange={(e) => {
                  const styling = JSON.parse(localBlock.styling || '{}');
                  styling.fontSize = e.target.value;
                  handleChange('styling', JSON.stringify(styling));
                }}
              >
                <MenuItem value={8}>8pt</MenuItem>
                <MenuItem value={10}>10pt</MenuItem>
                <MenuItem value={12}>12pt</MenuItem>
                <MenuItem value={14}>14pt</MenuItem>
                <MenuItem value={16}>16pt</MenuItem>
                <MenuItem value={18}>18pt</MenuItem>
                <MenuItem value={20}>20pt</MenuItem>
                <MenuItem value={24}>24pt</MenuItem>
              </Select>
            </FormControl>

            <FormControl fullWidth size="small">
              <InputLabel>Alignment</InputLabel>
              <Select
                value={JSON.parse(localBlock.styling || '{}').align || 'left'}
                label="Alignment"
                onChange={(e) => {
                  const styling = JSON.parse(localBlock.styling || '{}');
                  styling.align = e.target.value;
                  handleChange('styling', JSON.stringify(styling));
                }}
              >
                <MenuItem value="left">Left</MenuItem>
                <MenuItem value="center">Center</MenuItem>
                <MenuItem value="right">Right</MenuItem>
                <MenuItem value="justify">Justify</MenuItem>
              </Select>
            </FormControl>
          </>
        )}

        <Divider />

        <Typography variant="subtitle2">Options</Typography>

        <FormControlLabel
          control={
            <Switch
              checked={localBlock.isRequired || false}
              onChange={(e) => handleChange('isRequired', e.target.checked)}
            />
          }
          label="Required"
        />

        <FormControlLabel
          control={
            <Switch
              checked={localBlock.isVisible !== false}
              onChange={(e) => handleChange('isVisible', e.target.checked)}
            />
          }
          label="Visible"
        />

        <TextField
          fullWidth
          label="Configuration (JSON)"
          value={localBlock.configuration || '{}'}
          onChange={(e) => handleChange('configuration', e.target.value)}
          multiline
          rows={3}
          size="small"
          placeholder="{}"
        />
      </Box>
    </Paper>
  );
};

export default BlockPropertiesPanel;
