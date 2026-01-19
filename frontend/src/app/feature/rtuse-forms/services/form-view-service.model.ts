export interface FormViewRow {
  id: number | null;
  type: string | null;
  trackingNumber: string | null;
  preliminaryId: number | null;
  requestId: number | null;
  submittedDt: string | null; // ISO date string
  propSubDt: string | null; // ISO date string
  testName: string | null;
  consultantSiteId: string | null;
  consultantSiteName: string | null;
  consultantOtherSite: string | null;
  consultantName: string | null;
  consultantLanId: string | null;
  consultant2SiteId: string | null;
  consultant2SiteName: string | null;
  consultant2OtherSite: string | null;
  consultant2Name: string | null;
  consultant2LanId: string | null;
  submitterName: string | null;
  submitterLanId: string | null;
  liaisonAssigName: string | null;
  liaisonAssigLanId: string | null;
  regulatoryAssigned: boolean | null;
  priorityId: number | null;
  phaseDefId: number | null;
  phase: string | null;
  monitorApp: boolean | null;
  testType: string | null;
  sendOut: string | null;
  relatedSearches: string | null;
  fdaApproved: boolean | null;
  pcrBasedTest: boolean | null;
  mlpaBasedTest: boolean | null;
  luminexPlatform: boolean | null;
  regulatoryDueDt: string | null; // ISO date string
  notes: string | null;
  informedConsentNeeded: boolean | null;
  informedConsentCompleted: boolean | null;
  productUseId: number | null;
  analytes: string | null;
  monitorAppDesc: string | null;
}
