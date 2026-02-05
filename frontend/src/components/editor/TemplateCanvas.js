import React from 'react';
import {
  Paper,
  Typography,
  Box,
  IconButton,
} from '@mui/material';
import { Delete, DragIndicator } from '@mui/icons-material';
import { SortableContext, verticalListSortingStrategy, useSortable } from '@dnd-kit/sortable';
import { CSS } from '@dnd-kit/utilities';

const SortableBlock = ({ block, isSelected, onSelect, onDelete }) => {
  const {
    attributes,
    listeners,
    setNodeRef,
    transform,
    transition,
    isDragging,
  } = useSortable({ id: block.id });

  const style = {
    transform: CSS.Transform.toString(transform),
    transition,
    opacity: isDragging ? 0.5 : 1,
  };

  const getBlockPreview = (block) => {
    switch (block.type) {
      case 'HEADING':
        return <Typography variant="h6">{block.content || 'Heading Text'}</Typography>;
      case 'TEXT':
        return <Typography variant="body1">{block.content || 'Enter text here...'}</Typography>;
      case 'DATA_FIELD':
        return (
          <Typography variant="body2" color="primary">
            {block.dataBinding ? `{${block.dataBinding}}` : 'Select data field...'}
          </Typography>
        );
      case 'DATA_TABLE':
        return (
          <Box sx={{ border: '1px solid #ccc', p: 1 }}>
            <Typography variant="body2">Data Table</Typography>
          </Box>
        );
      case 'DIVIDER':
        return <Box sx={{ height: 2, bgcolor: 'divider' }} />;
      case 'PAGE_BREAK':
        return (
          <Box sx={{ borderTop: '2px dashed #999', pt: 1 }}>
            <Typography variant="caption" color="text.secondary">
              Page Break
            </Typography>
          </Box>
        );
      case 'IMAGE':
        return (
          <Box
            sx={{
              height: 100,
              bgcolor: 'grey.200',
              display: 'flex',
              alignItems: 'center',
              justifyContent: 'center',
            }}
          >
            <Typography variant="body2" color="text.secondary">
              Image Placeholder
            </Typography>
          </Box>
        );
      default:
        return <Typography variant="body2">{block.type}</Typography>;
    }
  };

  return (
    <Paper
      ref={setNodeRef}
      style={style}
      sx={{
        p: 2,
        mb: 1,
        cursor: 'move',
        border: isSelected ? '2px solid' : '1px solid',
        borderColor: isSelected ? 'primary.main' : 'divider',
        '&:hover': {
          borderColor: 'primary.light',
        },
      }}
      onClick={() => onSelect(block)}
    >
      <Box sx={{ display: 'flex', alignItems: 'flex-start', gap: 1 }}>
        <Box {...attributes} {...listeners} sx={{ cursor: 'grab', '&:active': { cursor: 'grabbing' } }}>
          <DragIndicator fontSize="small" />
        </Box>
        <Box sx={{ flexGrow: 1 }}>
          <Typography variant="caption" color="text.secondary" sx={{ display: 'block', mb: 0.5 }}>
            {block.type}
          </Typography>
          {getBlockPreview(block)}
        </Box>
        <IconButton
          size="small"
          color="error"
          onClick={(e) => {
            e.stopPropagation();
            onDelete(block.id);
          }}
        >
          <Delete fontSize="small" />
        </IconButton>
      </Box>
    </Paper>
  );
};

const TemplateCanvas = ({ blocks, selectedBlock, onSelectBlock, onDeleteBlock }) => {
  return (
    <Paper sx={{ p: 2, minHeight: '600px' }}>
      <Typography variant="h6" gutterBottom>
        Template Canvas
      </Typography>
      
      {blocks.length === 0 ? (
        <Box
          sx={{
            height: 400,
            display: 'flex',
            alignItems: 'center',
            justifyContent: 'center',
            border: '2px dashed',
            borderColor: 'divider',
            borderRadius: 1,
          }}
        >
          <Typography variant="body1" color="text.secondary">
            Drag and drop building blocks here to create your template
          </Typography>
        </Box>
      ) : (
        <SortableContext items={blocks.map(b => b.id)} strategy={verticalListSortingStrategy}>
          {blocks.map((block) => (
            <SortableBlock
              key={block.id}
              block={block}
              isSelected={selectedBlock?.id === block.id}
              onSelect={onSelectBlock}
              onDelete={onDeleteBlock}
            />
          ))}
        </SortableContext>
      )}
    </Paper>
  );
};

export default TemplateCanvas;
