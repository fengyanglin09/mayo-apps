export interface DivisionLabsModel {
  activeDivisions: string[] | null;
  inActiveDivisions: string[] | null;
  activeLabs: LabsModel[] | null;
  inActiveLabs: LabsModel[] | null
}

export interface LabsModel {
  lab: string | null;
  division: string | null;
}
