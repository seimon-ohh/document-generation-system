import React, { useState, useEffect } from 'react';
import {
  Box,
  Button,
  Container,
  Grid,
  Paper,
  TextField,
  Typography,
  FormControl,
  InputLabel,
  Select,
  MenuItem,
} from '@mui/material';
import { Save, ArrowBack } from '@mui/icons-material';
import { useNavigate, useParams } from 'react-router-dom';
import { DndContext, closestCenter, DragOverlay } from '@dnd-kit/core';
import { SortableContext, verticalListSortingStrategy } from '@dnd-kit/sortable';
import { templateApi } from '../services/api';
import BuildingBlockPalette from '../components/editor/BuildingBlockPalette';
import TemplateCanvas from '../components/editor/TemplateCanvas';
import BlockPropertiesPanel from '../components/editor/BlockPropertiesPanel';

const TemplateEditor = () => {
  const { id } = useParams();
  const navigate = useNavigate();
  const [template, setTemplate] = useState({
    name: '',
    description: '',
    type: 'PDF',
    scope: 'PRIVATE',
    blocks: [],
  });
  const [selectedBlock, setSelectedBlock] = useState(null);
  const [activeId, setActiveId] = useState(null);

  useEffect(() => {
    if (id) {
      loadTemplate();
    }
  }, [id]);

  const loadTemplate = async () => {
    try {
      const response = await templateApi.getById(id);
      setTemplate(response.data);
    } catch (error) {
      console.error('Error loading template:', error);
    }
  };

  const handleSave = async () => {
    try {
      if (id) {
        await templateApi.update(id, template);
      } else {
        template.createdBy = 'current-user'; // In real app, get from auth
        await templateApi.create(template);
      }
      navigate('/templates');
    } catch (error) {
      console.error('Error saving template:', error);
      alert('Error saving template: ' + error.message);
    }
  };

  const handleAddBlock = (blockType) => {
    const newBlock = {
      id: Date.now(), // Temporary ID for new blocks
      type: blockType,
      order: template.blocks.length,
      content: '',
      configuration: '{}',
      dataBinding: '',
      styling: '{}',
      isRequired: false,
      isVisible: true,
    };
    setTemplate({
      ...template,
      blocks: [...template.blocks, newBlock],
    });
  };

  const handleUpdateBlock = (blockId, updates) => {
    setTemplate({
      ...template,
      blocks: template.blocks.map((block) =>
        block.id === blockId ? { ...block, ...updates } : block
      ),
    });
  };

  const handleDeleteBlock = (blockId) => {
    setTemplate({
      ...template,
      blocks: template.blocks.filter((block) => block.id !== blockId),
    });
    if (selectedBlock?.id === blockId) {
      setSelectedBlock(null);
    }
  };

  const handleDragStart = (event) => {
    setActiveId(event.active.id);
  };

  const handleDragEnd = (event) => {
    const { active, over } = event;
    
    if (over && active.id !== over.id) {
      const oldIndex = template.blocks.findIndex((b) => b.id === active.id);
      const newIndex = template.blocks.findIndex((b) => b.id === over.id);
      
      const newBlocks = [...template.blocks];
      const [movedBlock] = newBlocks.splice(oldIndex, 1);
      newBlocks.splice(newIndex, 0, movedBlock);
      
      // Update order property
      newBlocks.forEach((block, index) => {
        block.order = index;
      });
      
      setTemplate({
        ...template,
        blocks: newBlocks,
      });
    }
    
    setActiveId(null);
  };

  return (
    <Container maxWidth="xl">
      <Box sx={{ mb: 3, display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
        <Box sx={{ display: 'flex', alignItems: 'center', gap: 2 }}>
          <Button startIcon={<ArrowBack />} onClick={() => navigate('/templates')}>
            Back
          </Button>
          <Typography variant="h4" component="h1">
            {id ? 'Edit Template' : 'New Template'}
          </Typography>
        </Box>
        <Button variant="contained" startIcon={<Save />} onClick={handleSave}>
          Save Template
        </Button>
      </Box>

      <Grid container spacing={3}>
        {/* Template Settings */}
        <Grid item xs={12}>
          <Paper sx={{ p: 2 }}>
            <Grid container spacing={2}>
              <Grid item xs={12} sm={6}>
                <TextField
                  fullWidth
                  label="Template Name"
                  value={template.name}
                  onChange={(e) => setTemplate({ ...template, name: e.target.value })}
                  required
                />
              </Grid>
              <Grid item xs={12} sm={3}>
                <FormControl fullWidth>
                  <InputLabel>Type</InputLabel>
                  <Select
                    value={template.type}
                    label="Type"
                    onChange={(e) => setTemplate({ ...template, type: e.target.value })}
                  >
                    <MenuItem value="PDF">PDF</MenuItem>
                    <MenuItem value="WORD">Word</MenuItem>
                    <MenuItem value="EXCEL">Excel</MenuItem>
                  </Select>
                </FormControl>
              </Grid>
              <Grid item xs={12} sm={3}>
                <FormControl fullWidth>
                  <InputLabel>Visibility</InputLabel>
                  <Select
                    value={template.scope}
                    label="Visibility"
                    onChange={(e) => setTemplate({ ...template, scope: e.target.value })}
                  >
                    <MenuItem value="PRIVATE">Private</MenuItem>
                    <MenuItem value="TEAM">Team</MenuItem>
                    <MenuItem value="ORGANIZATION">Organization</MenuItem>
                    <MenuItem value="PUBLIC">Public</MenuItem>
                  </Select>
                </FormControl>
              </Grid>
              <Grid item xs={12}>
                <TextField
                  fullWidth
                  label="Description"
                  value={template.description}
                  onChange={(e) => setTemplate({ ...template, description: e.target.value })}
                  multiline
                  rows={2}
                />
              </Grid>
            </Grid>
          </Paper>
        </Grid>

        {/* Building Block Palette */}
        <Grid item xs={12} md={3}>
          <BuildingBlockPalette onAddBlock={handleAddBlock} />
        </Grid>

        {/* Template Canvas */}
        <Grid item xs={12} md={6}>
          <DndContext
            collisionDetection={closestCenter}
            onDragStart={handleDragStart}
            onDragEnd={handleDragEnd}
          >
            <TemplateCanvas
              blocks={template.blocks}
              selectedBlock={selectedBlock}
              onSelectBlock={setSelectedBlock}
              onDeleteBlock={handleDeleteBlock}
            />
            <DragOverlay>
              {activeId ? (
                <Paper sx={{ p: 2, opacity: 0.8 }}>
                  Dragging...
                </Paper>
              ) : null}
            </DragOverlay>
          </DndContext>
        </Grid>

        {/* Block Properties Panel */}
        <Grid item xs={12} md={3}>
          <BlockPropertiesPanel
            block={selectedBlock}
            onUpdate={(updates) => selectedBlock && handleUpdateBlock(selectedBlock.id, updates)}
          />
        </Grid>
      </Grid>
    </Container>
  );
};

export default TemplateEditor;
