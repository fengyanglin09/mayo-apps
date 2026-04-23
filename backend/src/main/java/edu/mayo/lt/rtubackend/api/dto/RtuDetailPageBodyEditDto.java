package edu.mayo.lt.rtubackend.api.dto;

import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.RTUQuestionDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Assay;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Form;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Platform;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.RocheRoyaltyChklist;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.Request;

import java.util.Comparator;
import java.util.List;

public record RtuDetailPageBodyEditDto(
        String formVersion,
        Boolean specialRTURequest,
        Boolean prioritization,
        String prioritizationDesc,
        Boolean modstoExistingTest,
        String currentReportingName,
        String currentTestID,
        String currentPublishedName,
        String currentSecondTestID,
        String existingRtuNbr,
        String additionalChanges,
        Boolean haveKit,
        Boolean haveSop,
        Boolean thirdPartyRights,
        String diseaseClinApps,
        String reagentsList,
        String reagentsDesc,
        String analytes,
        AssayEditDto assay,
        PlatformEditDto platform,
        String samplePrep,
        Boolean luminexPlatform,
        String techPlatform,
        String interpretations,
        Boolean screeningTest,
        Boolean reflexTest,
        Boolean partOfPanel,
        Boolean notApplicable,
        Boolean validationIP,
        Boolean prelimFormSubmitted,
        String preTrackingNumber,
        Boolean inventionDisclosure,
        Boolean sentOutsideMayo,
        String referenceLabDes,
        Boolean offeredToExClients,
        Boolean pcrBasedTest,
        Boolean mlpaBasedTest,
        Boolean rtuUpdate,
        Boolean regulatoryClassification,
        Boolean listITReq,
        Boolean sharedIDTest,
        String reportingName,
        String testID,
        String publishedName,
        String secondTestID,
        String originalLocation,
        Boolean testModifications,
        String modifications,
        Character fdaApproved,
        String fdaApprovedKitInsert,
        Boolean fdaInstruction,
        String instructionModification,
        Boolean panelTest,
        String panelTestDetails,
        Boolean applyRocheRoyalty,
        String rocheRoyaltyNotes,
        String termAndAbbrev,
        String specimenType,
        String systemPlatform,
        String protocols,
        String reagentsSupplies,
        String instrumentsSoftware,
        List<RocheRoyaltyChecklistEditItemDto> rocheRoyaltyChecklist,
        List<RTUQuestionDto> rtuQuestions
) {

        public static RtuDetailPageBodyEditDto fromEntities(
            Form form,
            Request request,
            Assay assay,
            Platform platform,
            List<RTUQuestionDto> rtuQuestions,
            List<RocheRoyaltyChklist> rocheRoyaltyChecklist
        ) {
        return new RtuDetailPageBodyEditDto(
                form == null ? null : form.getVersion(),
                request == null ? Boolean.FALSE : request.getSpecialRTURequest(),
                request == null ? Boolean.FALSE : request.getPrioritization(),
                request == null ? null : request.getPrioritizationDesc(),
                request == null ? Boolean.FALSE : request.getModstoExistingTest(),
                request == null ? null : request.getCurrentReportingName(),
                request == null ? null : request.getCurrentTestID(),
                request == null ? null : request.getCurrentPublishedName(),
                request == null ? null : request.getCurrentSecondTestID(),
                request == null ? null : request.getExistingRtuNbr(),
                request == null ? null : request.getAdditionalChanges(),
                form == null ? Boolean.FALSE : form.getHaveKit(),
                form == null ? Boolean.FALSE : form.getHaveSop(),
                form == null ? Boolean.FALSE : form.getThirdPartyRights(),
                request == null ? null : request.getDiseaseClinApps(),
                request == null ? null : request.getReagentsList(),
                request == null ? null : request.getReagentsDesc(),
                form == null ? null : form.getAnalytes(),
                AssayEditDto.fromEntity(assay),
                PlatformEditDto.fromEntity(platform),
                request == null ? null : request.getSamplePrep(),
                request == null ? Boolean.FALSE : request.getLuminexPlatform(),
                request == null ? null : request.getTechPlatform(),
                request == null ? null : request.getInterpretations(),
                request == null ? Boolean.FALSE : request.getScreeningTest(),
                request == null ? Boolean.FALSE : request.getReflexTest(),
                request == null ? Boolean.FALSE : request.getPartOfPanel(),
                request == null ? Boolean.FALSE : request.getNotApplicable(),
                request == null ? Boolean.FALSE : request.getValidationIP(),
                request == null ? Boolean.FALSE : request.getPrelimFormSubmitted(),
                request == null ? null : request.getPreTrackingNumber(),
                request == null ? Boolean.FALSE : request.getInventionDisclosure(),
                request == null ? Boolean.FALSE : request.getSentOutsideMayo(),
                request == null ? null : request.getReferenceLabDes(),
                request == null ? Boolean.FALSE : request.getOfferedToExClients(),
                request == null ? Boolean.FALSE : request.getPcrBasedTest(),
                request == null ? Boolean.FALSE : request.getMlpaBasedTest(),
                request == null ? Boolean.FALSE : request.getRtuUpdate(),
                request == null ? Boolean.FALSE : request.getRegulatoryClassification(),
                request == null ? Boolean.FALSE : request.getListITReq(),
                request == null ? Boolean.FALSE : request.getSharedIDTest(),
                request == null ? null : request.getReportingName(),
                request == null ? null : request.getTestID(),
                request == null ? null : request.getPublishedName(),
                request == null ? null : request.getSecondTestID(),
                request == null ? null : request.getOriginalLocation(),
                request == null ? Boolean.FALSE : request.getTestModifications(),
                request == null ? null : request.getModifications(),
                request == null ? null : request.getFdaApproved(),
                request == null ? null : request.getFdaApprovedKitInsert(),
                request == null ? Boolean.FALSE : request.getFdaInstruction(),
                request == null ? null : request.getInstructionModification(),
                request == null ? Boolean.FALSE : request.getPanelTest(),
                request == null ? null : request.getPanelTestDetails(),
                request == null ? Boolean.FALSE : request.getApplyRocheRoyalty(),
                request == null ? null : request.getRocheRoyaltyNotes(),
                request == null ? null : request.getTermAndAbbrev(),
                request == null ? null : request.getSpecimenType(),
                request == null ? null : request.getSystemPlatform(),
                request == null ? null : request.getProtocols(),
                request == null ? null : request.getReagentsSupplies(),
                request == null ? null : request.getInstrumentsSoftware(),
                rocheRoyaltyChecklist == null
                    ? List.of()
                    : rocheRoyaltyChecklist.stream()
                    .sorted(Comparator
                        .comparing((RocheRoyaltyChklist item) -> item.getRocheRoyaltyDef() == null ? null : item.getRocheRoyaltyDef().getCategoryOrder(), Comparator.nullsLast(Integer::compareTo))
                        .thenComparing(item -> item.getRocheRoyaltyDef() == null ? null : item.getRocheRoyaltyDef().getLabelOrder(), Comparator.nullsLast(Integer::compareTo)))
                    .map(RocheRoyaltyChecklistEditItemDto::fromEntity)
                    .toList(),
                rtuQuestions
        );
    }

            public record RocheRoyaltyChecklistEditItemDto(
                Long id,
                Long rocheRoyaltyDefId,
                String category,
                String label,
                String type,
                String textValue
            ) {
            public static RocheRoyaltyChecklistEditItemDto fromEntity(RocheRoyaltyChklist entity) {
                return new RocheRoyaltyChecklistEditItemDto(
                    entity == null ? null : entity.getId(),
                    entity == null || entity.getRocheRoyaltyDef() == null ? null : entity.getRocheRoyaltyDef().getId(),
                    entity == null || entity.getRocheRoyaltyDef() == null ? null : entity.getRocheRoyaltyDef().getCategory(),
                    entity == null || entity.getRocheRoyaltyDef() == null ? null : entity.getRocheRoyaltyDef().getLabel(),
                    entity == null || entity.getRocheRoyaltyDef() == null ? null : entity.getRocheRoyaltyDef().getType(),
                    entity == null ? null : entity.getTextValue()
                );
            }
            }

    public record AssayEditDto(
            Boolean cghArray,
            Boolean cish,
            Boolean culture,
            Boolean dnaSeq,
            Boolean elisa,
            Boolean enzymaticAssay,
            Boolean fish,
            Boolean flowCytometry,
            Boolean genotyping,
            Boolean hplc,
            Boolean immunoassay,
            Boolean immunoFl,
            Boolean massSpec,
            Boolean mlpa,
            Boolean multiplexSpec,
            Boolean nextGen,
            Boolean pcr,
            Boolean other,
            String description
    ) {
        public static AssayEditDto fromEntity(Assay entity) {
            return new AssayEditDto(
                    entity == null ? Boolean.FALSE : entity.getCghArray(),
                    entity == null ? Boolean.FALSE : entity.getCish(),
                    entity == null ? Boolean.FALSE : entity.getCulture(),
                    entity == null ? Boolean.FALSE : entity.getDnaSeq(),
                    entity == null ? Boolean.FALSE : entity.getElisa(),
                    entity == null ? Boolean.FALSE : entity.getEnzymaticAssay(),
                    entity == null ? Boolean.FALSE : entity.getFish(),
                    entity == null ? Boolean.FALSE : entity.getFlowCytometry(),
                    entity == null ? Boolean.FALSE : entity.getGenotyping(),
                    entity == null ? Boolean.FALSE : entity.getHplc(),
                    entity == null ? Boolean.FALSE : entity.getImmunoassay(),
                    entity == null ? Boolean.FALSE : entity.getImmunoFl(),
                    entity == null ? Boolean.FALSE : entity.getMassSpec(),
                    entity == null ? Boolean.FALSE : entity.getMlpa(),
                    entity == null ? Boolean.FALSE : entity.getMultiplexSpec(),
                    entity == null ? Boolean.FALSE : entity.getNextGen(),
                    entity == null ? Boolean.FALSE : entity.getPcr(),
                    entity == null ? Boolean.FALSE : entity.getOther(),
                    entity == null ? null : entity.getDescription()
            );
        }
    }

    public record PlatformEditDto(
            Boolean luminex,
            Boolean nucleicAcids,
            Boolean clickIt,
            Boolean enzymatic,
            Boolean bridged,
            Boolean trackerSys,
            Boolean prolongGold,
            Boolean bioprdictive,
            Boolean none
    ) {
        public static PlatformEditDto fromEntity(Platform entity) {
            return new PlatformEditDto(
                    entity == null ? Boolean.FALSE : entity.getLuminex(),
                    entity == null ? Boolean.FALSE : entity.getNucleicAcids(),
                    entity == null ? Boolean.FALSE : entity.getClickIt(),
                    entity == null ? Boolean.FALSE : entity.getEnzymatic(),
                    entity == null ? Boolean.FALSE : entity.getBridged(),
                    entity == null ? Boolean.FALSE : entity.getTrackerSys(),
                    entity == null ? Boolean.FALSE : entity.getProlongGold(),
                    entity == null ? Boolean.FALSE : entity.getBioprdictive(),
                    entity == null ? Boolean.FALSE : entity.getNone()
            );
        }
    }
}