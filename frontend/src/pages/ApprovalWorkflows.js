import React, { useState } from 'react';
import {
  Box,
  Button,
  Card,
  CardContent,
  Container,
  Typography,
  Chip,
  List,
  ListItem,
  ListItemText,
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions,
  TextField,
  Stepper,
  Step,
  StepLabel,
  Paper,
} from '@mui/material';
import { CheckCircle, Cancel, HourglassEmpty } from '@mui/icons-material';

const ApprovalWorkflows = () => {
  const [workflows, setWorkflows] = useState([
    {
      id: 1,
      templateName: 'Safety Data Sheet Template',
      requestedBy: 'john.doe@company.com',
      requestedAt: '2024-02-05T10:30:00',
      status: 'PENDING',
      totalDocuments: 5,
      currentStep: 0,
      steps: [
        {
          stepOrder: 0,
          approverEmail: 'supervisor@company.com',
          approverRole: 'Supervisor',
          status: 'PENDING',
        },
        {
          stepOrder: 1,
          approverEmail: 'quality@company.com',
          approverRole: 'Quality Manager',
          status: 'PENDING',
        },
      ],
    },
    {
      id: 2,
      templateName: 'Regulatory Document Template',
      requestedBy: 'jane.smith@company.com',
      requestedAt: '2024-02-04T14:20:00',
      status: 'IN_REVIEW',
      totalDocuments: 10,
      currentStep: 0,
      steps: [
        {
          stepOrder: 0,
          approverEmail: 'supervisor@company.com',
          approverRole: 'Supervisor',
          status: 'IN_REVIEW',
        },
        {
          stepOrder: 1,
          approverEmail: 'regulatory@company.com',
          approverRole: 'Regulatory Manager',
          status: 'PENDING',
        },
      ],
    },
  ]);
  const [selectedWorkflow, setSelectedWorkflow] = useState(null);
  const [reviewDialogOpen, setReviewDialogOpen] = useState(false);
  const [comments, setComments] = useState('');

  const getStatusIcon = (status) => {
    switch (status) {
      case 'APPROVED':
        return <CheckCircle color="success" />;
      case 'REJECTED':
        return <Cancel color="error" />;
      case 'PENDING':
      case 'IN_REVIEW':
        return <HourglassEmpty color="warning" />;
      default:
        return null;
    }
  };

  const getStatusColor = (status) => {
    switch (status) {
      case 'APPROVED':
        return 'success';
      case 'REJECTED':
        return 'error';
      case 'IN_REVIEW':
        return 'warning';
      case 'PENDING':
        return 'default';
      default:
        return 'default';
    }
  };

  const handleReview = (workflow) => {
    setSelectedWorkflow(workflow);
    setReviewDialogOpen(true);
  };

  const handleApprove = () => {
    alert('Approved! (Backend implementation pending)');
    setReviewDialogOpen(false);
    setComments('');
    // TODO: Call approval API
  };

  const handleReject = () => {
    if (!comments.trim()) {
      alert('Please provide a reason for rejection');
      return;
    }
    alert('Rejected! (Backend implementation pending)');
    setReviewDialogOpen(false);
    setComments('');
    // TODO: Call rejection API
  };

  return (
    <Container maxWidth="lg">
      <Typography variant="h4" component="h1" gutterBottom>
        Approval Workflows
      </Typography>

      <Box sx={{ display: 'flex', gap: 2, mb: 3 }}>
        <Chip label={`${workflows.filter(w => w.status === 'PENDING').length} Pending`} />
        <Chip label={`${workflows.filter(w => w.status === 'IN_REVIEW').length} In Review`} />
      </Box>

      {workflows.length === 0 ? (
        <Card>
          <CardContent>
            <Typography variant="body1" color="text.secondary" align="center">
              No approval workflows yet
            </Typography>
          </CardContent>
        </Card>
      ) : (
        <Box sx={{ display: 'flex', flexDirection: 'column', gap: 2 }}>
          {workflows.map((workflow) => (
            <Card key={workflow.id}>
              <CardContent>
                <Box sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'flex-start', mb: 2 }}>
                  <Box>
                    <Typography variant="h6">{workflow.templateName}</Typography>
                    <Typography variant="body2" color="text.secondary">
                      Requested by {workflow.requestedBy}
                    </Typography>
                    <Typography variant="body2" color="text.secondary">
                      {new Date(workflow.requestedAt).toLocaleString()}
                    </Typography>
                  </Box>
                  <Chip
                    label={workflow.status}
                    color={getStatusColor(workflow.status)}
                    icon={getStatusIcon(workflow.status)}
                  />
                </Box>

                <Typography variant="body2" sx={{ mb: 2 }}>
                  Documents to generate: <strong>{workflow.totalDocuments}</strong>
                </Typography>

                <Paper sx={{ p: 2, bgcolor: 'grey.50' }}>
                  <Typography variant="subtitle2" gutterBottom>
                    Approval Steps
                  </Typography>
                  <Stepper activeStep={workflow.currentStep} alternativeLabel>
                    {workflow.steps.map((step, index) => (
                      <Step key={index}>
                        <StepLabel>
                          <Typography variant="caption">{step.approverRole}</Typography>
                          <Typography variant="caption" display="block" color="text.secondary">
                            {step.approverEmail}
                          </Typography>
                        </StepLabel>
                      </Step>
                    ))}
                  </Stepper>
                </Paper>

                {workflow.status !== 'APPROVED' && workflow.status !== 'REJECTED' && (
                  <Box sx={{ mt: 2, display: 'flex', gap: 1 }}>
                    <Button
                      variant="contained"
                      onClick={() => handleReview(workflow)}
                    >
                      Review
                    </Button>
                  </Box>
                )}
              </CardContent>
            </Card>
          ))}
        </Box>
      )}

      {/* Review Dialog */}
      <Dialog
        open={reviewDialogOpen}
        onClose={() => setReviewDialogOpen(false)}
        maxWidth="md"
        fullWidth
      >
        <DialogTitle>Review Workflow</DialogTitle>
        <DialogContent>
          {selectedWorkflow && (
            <Box>
              <Typography variant="subtitle1" gutterBottom>
                {selectedWorkflow.templateName}
              </Typography>
              <Typography variant="body2" color="text.secondary" gutterBottom>
                Documents to generate: {selectedWorkflow.totalDocuments}
              </Typography>
              <Typography variant="body2" color="text.secondary" gutterBottom>
                Requested by: {selectedWorkflow.requestedBy}
              </Typography>

              <TextField
                fullWidth
                label="Comments"
                value={comments}
                onChange={(e) => setComments(e.target.value)}
                multiline
                rows={4}
                sx={{ mt: 3 }}
                placeholder="Add your review comments here..."
              />
            </Box>
          )}
        </DialogContent>
        <DialogActions>
          <Button onClick={() => setReviewDialogOpen(false)}>Cancel</Button>
          <Button onClick={handleReject} color="error">
            Reject
          </Button>
          <Button onClick={handleApprove} variant="contained" color="success">
            Approve
          </Button>
        </DialogActions>
      </Dialog>
    </Container>
  );
};

export default ApprovalWorkflows;
