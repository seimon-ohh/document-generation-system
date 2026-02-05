import React, { useState, useEffect } from 'react';
import {
  Paper,
  Typography,
  List,
  ListItem,
  ListItemButton,
  ListItemIcon,
  ListItemText,
  Accordion,
  AccordionSummary,
  AccordionDetails,
  TextField,
  Box,
} from '@mui/material';
import {
  ExpandMore,
  TextFields,
  Title,
  Image,
  TableChart,
  DataObject,
  ViewColumn,
  HorizontalRule,
  InsertPageBreak,
} from '@mui/icons-material';
import { buildingBlockApi } from '../../services/api';

const blockTypeIcons = {
  TEXT: <TextFields />,
  HEADING: <Title />,
  IMAGE: <Image />,
  DATA_FIELD: <DataObject />,
  DATA_TABLE: <TableChart />,
  TWO_COLUMN: <ViewColumn />,
  DIVIDER: <HorizontalRule />,
  PAGE_BREAK: <InsertPageBreak />,
};

const BuildingBlockPalette = ({ onAddBlock }) => {
  const [savedBlocks, setSavedBlocks] = useState([]);
  const [searchTerm, setSearchTerm] = useState('');

  useEffect(() => {
    loadSavedBlocks();
  }, []);

  const loadSavedBlocks = async () => {
    try {
      const response = await buildingBlockApi.getAll();
      setSavedBlocks(response.data);
    } catch (error) {
      console.error('Error loading building blocks:', error);
    }
  };

  const basicBlocks = [
    { type: 'HEADING', label: 'Heading' },
    { type: 'TEXT', label: 'Text' },
    { type: 'IMAGE', label: 'Image' },
    { type: 'DIVIDER', label: 'Divider' },
  ];

  const dataBlocks = [
    { type: 'DATA_FIELD', label: 'Data Field' },
    { type: 'DATA_TABLE', label: 'Data Table' },
  ];

  const layoutBlocks = [
    { type: 'TWO_COLUMN', label: 'Two Columns' },
    { type: 'THREE_COLUMN', label: 'Three Columns' },
    { type: 'SECTION', label: 'Section' },
    { type: 'PAGE_BREAK', label: 'Page Break' },
  ];

  const filteredSavedBlocks = savedBlocks.filter(block =>
    block.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
    block.tags?.toLowerCase().includes(searchTerm.toLowerCase())
  );

  return (
    <Paper sx={{ p: 2, height: '100%' }}>
      <Typography variant="h6" gutterBottom>
        Building Blocks
      </Typography>
      
      <TextField
        fullWidth
        size="small"
        placeholder="Search blocks..."
        value={searchTerm}
        onChange={(e) => setSearchTerm(e.target.value)}
        sx={{ mb: 2 }}
      />

      <Accordion defaultExpanded>
        <AccordionSummary expandIcon={<ExpandMore />}>
          <Typography>Basic Blocks</Typography>
        </AccordionSummary>
        <AccordionDetails sx={{ p: 0 }}>
          <List dense>
            {basicBlocks.map((block) => (
              <ListItem key={block.type} disablePadding>
                <ListItemButton onClick={() => onAddBlock(block.type)}>
                  <ListItemIcon sx={{ minWidth: 36 }}>
                    {blockTypeIcons[block.type]}
                  </ListItemIcon>
                  <ListItemText primary={block.label} />
                </ListItemButton>
              </ListItem>
            ))}
          </List>
        </AccordionDetails>
      </Accordion>

      <Accordion>
        <AccordionSummary expandIcon={<ExpandMore />}>
          <Typography>Data Blocks</Typography>
        </AccordionSummary>
        <AccordionDetails sx={{ p: 0 }}>
          <List dense>
            {dataBlocks.map((block) => (
              <ListItem key={block.type} disablePadding>
                <ListItemButton onClick={() => onAddBlock(block.type)}>
                  <ListItemIcon sx={{ minWidth: 36 }}>
                    {blockTypeIcons[block.type]}
                  </ListItemIcon>
                  <ListItemText primary={block.label} />
                </ListItemButton>
              </ListItem>
            ))}
          </List>
        </AccordionDetails>
      </Accordion>

      <Accordion>
        <AccordionSummary expandIcon={<ExpandMore />}>
          <Typography>Layout Blocks</Typography>
        </AccordionSummary>
        <AccordionDetails sx={{ p: 0 }}>
          <List dense>
            {layoutBlocks.map((block) => (
              <ListItem key={block.type} disablePadding>
                <ListItemButton onClick={() => onAddBlock(block.type)}>
                  <ListItemIcon sx={{ minWidth: 36 }}>
                    {blockTypeIcons[block.type]}
                  </ListItemIcon>
                  <ListItemText primary={block.label} />
                </ListItemButton>
              </ListItem>
            ))}
          </List>
        </AccordionDetails>
      </Accordion>

      {filteredSavedBlocks.length > 0 && (
        <Accordion>
          <AccordionSummary expandIcon={<ExpandMore />}>
            <Typography>Saved Blocks ({filteredSavedBlocks.length})</Typography>
          </AccordionSummary>
          <AccordionDetails sx={{ p: 0 }}>
            <List dense>
              {filteredSavedBlocks.map((block) => (
                <ListItem key={block.id} disablePadding>
                  <ListItemButton onClick={() => onAddBlock(block.type)}>
                    <ListItemIcon sx={{ minWidth: 36 }}>
                      {blockTypeIcons[block.type]}
                    </ListItemIcon>
                    <ListItemText
                      primary={block.name}
                      secondary={block.category}
                    />
                  </ListItemButton>
                </ListItem>
              ))}
            </List>
          </AccordionDetails>
        </Accordion>
      )}
    </Paper>
  );
};

export default BuildingBlockPalette;
