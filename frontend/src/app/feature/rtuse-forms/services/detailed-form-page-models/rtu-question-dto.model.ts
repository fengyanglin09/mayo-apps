export interface RTUQuestionDto {
  id: number;
  code: string;
  section?: string;
  questionOrder?: number;
  question: string;
  quesType?: string;
  typeContent?: string;
  updtUser: string;
  updtTime: string;
  active: boolean;
}

