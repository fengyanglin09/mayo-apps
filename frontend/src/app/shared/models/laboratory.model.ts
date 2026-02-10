export interface LaboratoryDto {
  id: number;
  division: DivisionDto;
  updtUser: string;
  updtTime: string; // ISO date string
  active: boolean;
  name?: string;
}

export interface DivisionDto {
  id: number;
  updtUser: string;
  updtTime: string; // ISO date string
  active: boolean;
  name?: string;
  regulatoryUserId?: number;
  site?: SiteDto;
}

export interface SiteDto {
  id: number;
  updtUser: string;
  updtTime: string; // ISO date string
  active: boolean;
  name?: string;
  divisionAndLaboratorySupport: boolean;
  siteOrder?: number;
}

