package edu.mayo.lt.rtubackend.api.service.detailedFormPage;

import edu.mayo.lt.rtubackend.api.dto.RtuDetailPageBodyEditDto;
import edu.mayo.lt.rtubackend.api.dto.RtuDetailPageBodySectionDto;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.application.appUser.model.UserEntity;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.dto.*;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.model.*;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.AssayRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.FormRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.LinkRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.PlatformRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.RequestRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.repository.RocheRoyaltyChklistRepository;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service.FormService;
import edu.mayo.lt.rtubackend.persistence.jpa.domain.RTUEForm.service.RtuQuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DetailedFormPageBodySectionService {

    private final FormService formService;
    private final FormRepository formRepository;
    private final RequestRepository requestRepository;
    private final AssayRepository assayRepository;
    private final PlatformRepository platformRepository;
    private final LinkRepository linkRepository;
    private final RocheRoyaltyChklistRepository rocheRoyaltyChklistRepository;
    private final RtuQuestionService rtuQuestionService;

    @Transactional(readOnly = true)
    public RtuDetailPageBodySectionDto getDetailedFormBodySection(String formTrackingNumber) {
        Form form = formService.resolveUniqueFormByTrackingNumber(formTrackingNumber);
        Request request = form.getRequest();
        Assay assay = request == null ? null : request.getAssay();
        Platform platform = request == null ? null : request.getPlatforms();

        List<LinkDto> links = linkRepository.findByFormId(form.getId()).stream()
                .map(LinkDto::fromEntity)
                .toList();

        List<RtuDetailPageBodySectionDto.RocheRoyaltyChecklistItemDto> rocheRoyaltyChecklist = request == null
                ? List.of()
                : rocheRoyaltyChklistRepository.findByRequestId(request.getId()).stream()
                .sorted(Comparator
                        .comparing((RocheRoyaltyChklist item) -> item.getRocheRoyaltyDef() == null ? null : item.getRocheRoyaltyDef().getCategoryOrder(), Comparator.nullsLast(Integer::compareTo))
                        .thenComparing(item -> item.getRocheRoyaltyDef() == null ? null : item.getRocheRoyaltyDef().getLabelOrder(), Comparator.nullsLast(Integer::compareTo)))
                .map(this::toChecklistDto)
                .toList();

        return new RtuDetailPageBodySectionDto(
                FormDto.fromEntity(form),
                RequestDto.fromEntity(request),
                AssayDto.fromEntity(assay),
                PlatformDto.fromEntity(platform),
                form.getProductUseDef() == null ? null : form.getProductUseDef().getProductUse(),
                links,
                rtuQuestionService.findAllRTUQuestions(),
                rocheRoyaltyChecklist
        );
    }

        @Transactional(readOnly = true)
        public RtuDetailPageBodyEditDto getDetailedFormBodyEdit(String formTrackingNumber) {
                Form form = formService.resolveUniqueFormByTrackingNumber(formTrackingNumber);
                Request request = form.getRequest();
                Assay assay = request == null ? null : request.getAssay();
                Platform platform = request == null ? null : request.getPlatforms();
                List<RocheRoyaltyChklist> rocheRoyaltyChecklist = request == null
                        ? List.of()
                        : rocheRoyaltyChklistRepository.findByRequestId(request.getId());

                return RtuDetailPageBodyEditDto.fromEntities(
                                form,
                                request,
                                assay,
                                platform,
                                rtuQuestionService.findAllRTUQuestions(),
                                rocheRoyaltyChecklist
                );
        }

        @Transactional
        public RtuDetailPageBodyEditDto updateDetailedFormBodyEdit(RtuDetailPageBodyEditDto dto, String formTrackingNumber, UserEntity user) {
                Form form = formService.resolveUniqueFormByTrackingNumber(formTrackingNumber);
                Request request = resolveRequest(form, user);

                form.setUpdtUser(user.getLanId());
                form.setUpdtTime(Instant.now());
                form.setHaveKit(bool(dto.haveKit()));
                form.setHaveSop(bool(dto.haveSop()));
                form.setThirdPartyRights(bool(dto.thirdPartyRights()));
                form.setAnalytes(dto.analytes());

                request.setUpdtUser(user.getLanId());
                request.setUpdtTime(Instant.now());
                request.setSpecialRTURequest(bool(dto.specialRTURequest()));
                request.setPrioritization(bool(dto.prioritization()));
                request.setPrioritizationDesc(dto.prioritizationDesc());
                request.setModstoExistingTest(bool(dto.modstoExistingTest()));
                request.setCurrentReportingName(dto.currentReportingName());
                request.setCurrentTestID(dto.currentTestID());
                request.setCurrentPublishedName(dto.currentPublishedName());
                request.setCurrentSecondTestID(dto.currentSecondTestID());
                request.setExistingRtuNbr(dto.existingRtuNbr());
                request.setAdditionalChanges(dto.additionalChanges());
                request.setDiseaseClinApps(dto.diseaseClinApps());
                request.setReagentsList(dto.reagentsList());
                request.setReagentsDesc(dto.reagentsDesc());
                request.setSamplePrep(dto.samplePrep());
                request.setLuminexPlatform(bool(dto.luminexPlatform()));
                request.setTechPlatform(dto.techPlatform());
                request.setInterpretations(dto.interpretations());
                request.setScreeningTest(bool(dto.screeningTest()));
                request.setReflexTest(bool(dto.reflexTest()));
                request.setPartOfPanel(bool(dto.partOfPanel()));
                request.setNotApplicable(bool(dto.notApplicable()));
                request.setValidationIP(bool(dto.validationIP()));
                request.setPrelimFormSubmitted(bool(dto.prelimFormSubmitted()));
                request.setPreTrackingNumber(dto.preTrackingNumber());
                request.setInventionDisclosure(bool(dto.inventionDisclosure()));
                request.setSentOutsideMayo(bool(dto.sentOutsideMayo()));
                request.setReferenceLabDes(dto.referenceLabDes());
                request.setOfferedToExClients(bool(dto.offeredToExClients()));
                request.setPcrBasedTest(bool(dto.pcrBasedTest()));
                request.setMlpaBasedTest(bool(dto.mlpaBasedTest()));
                request.setRtuUpdate(bool(dto.rtuUpdate()));
                request.setRegulatoryClassification(bool(dto.regulatoryClassification()));
                request.setListITReq(bool(dto.listITReq()));
                request.setSharedIDTest(bool(dto.sharedIDTest()));
                request.setReportingName(dto.reportingName());
                request.setTestID(dto.testID());
                request.setPublishedName(dto.publishedName());
                request.setSecondTestID(dto.secondTestID());
                request.setOriginalLocation(dto.originalLocation());
                request.setTestModifications(bool(dto.testModifications()));
                request.setModifications(dto.modifications());
                request.setFdaApproved(dto.fdaApproved());
                request.setFdaApprovedKitInsert(dto.fdaApprovedKitInsert());
                request.setFdaInstruction(bool(dto.fdaInstruction()));
                request.setInstructionModification(dto.instructionModification());
                request.setPanelTest(bool(dto.panelTest()));
                request.setPanelTestDetails(dto.panelTestDetails());
                request.setApplyRocheRoyalty(bool(dto.applyRocheRoyalty()));
                request.setRocheRoyaltyNotes(dto.rocheRoyaltyNotes());
                request.setTermAndAbbrev(dto.termAndAbbrev());
                request.setSpecimenType(dto.specimenType());
                request.setSystemPlatform(dto.systemPlatform());
                request.setProtocols(dto.protocols());
                request.setReagentsSupplies(dto.reagentsSupplies());
                request.setInstrumentsSoftware(dto.instrumentsSoftware());

                request.setAssay(updateAssay(request.getAssay(), dto.assay(), user));
                request.setPlatforms(updatePlatform(request.getPlatforms(), dto.platform(), user));

                requestRepository.save(request);
                formRepository.save(form);
                updateRocheRoyaltyChecklist(request, dto.rocheRoyaltyChecklist(), user);

                return getDetailedFormBodyEdit(formTrackingNumber);
        }

    private RtuDetailPageBodySectionDto.RocheRoyaltyChecklistItemDto toChecklistDto(RocheRoyaltyChklist entity) {
        String answer = entity.getTextValue();
        if (entity.getRocheRoyaltyDef() != null && "bit".equalsIgnoreCase(entity.getRocheRoyaltyDef().getType())) {
            answer = Boolean.parseBoolean(entity.getTextValue()) ? "Yes" : "No";
        }

        return new RtuDetailPageBodySectionDto.RocheRoyaltyChecklistItemDto(
                entity.getRocheRoyaltyDef() == null ? null : entity.getRocheRoyaltyDef().getCategory(),
                entity.getRocheRoyaltyDef() == null ? null : entity.getRocheRoyaltyDef().getLabel(),
                answer
        );
    }

        private Request resolveRequest(Form form, UserEntity user) {
                Request request = form.getRequest();
                if (request != null) {
                        return request;
                }

                Request created = new Request();
                created.setUpdtUser(user.getLanId());
                created.setUpdtTime(Instant.now());
                Request saved = requestRepository.save(created);
                form.setRequest(saved);
                return saved;
        }

        private Assay updateAssay(Assay assay, RtuDetailPageBodyEditDto.AssayEditDto dto, UserEntity user) {
                Assay target = assay == null ? new Assay() : assay;

                target.setUpdtUser(user.getLanId());
                target.setUpdtTime(Instant.now());

                if (dto != null) {
                        target.setCghArray(bool(dto.cghArray()));
                        target.setCish(bool(dto.cish()));
                        target.setCulture(bool(dto.culture()));
                        target.setDnaSeq(bool(dto.dnaSeq()));
                        target.setElisa(bool(dto.elisa()));
                        target.setEnzymaticAssay(bool(dto.enzymaticAssay()));
                        target.setFish(bool(dto.fish()));
                        target.setFlowCytometry(bool(dto.flowCytometry()));
                        target.setGenotyping(bool(dto.genotyping()));
                        target.setHplc(bool(dto.hplc()));
                        target.setImmunoassay(bool(dto.immunoassay()));
                        target.setImmunoFl(bool(dto.immunoFl()));
                        target.setMassSpec(bool(dto.massSpec()));
                        target.setMlpa(bool(dto.mlpa()));
                        target.setMultiplexSpec(bool(dto.multiplexSpec()));
                        target.setNextGen(bool(dto.nextGen()));
                        target.setPcr(bool(dto.pcr()));
                        target.setOther(bool(dto.other()));
                        target.setDescription(dto.description());
                }

                return assayRepository.save(target);
        }

        private Platform updatePlatform(Platform platform, RtuDetailPageBodyEditDto.PlatformEditDto dto, UserEntity user) {
                Platform target = platform == null ? new Platform() : platform;

                target.setUpdtUser(user.getLanId());
                target.setUpdtTime(Instant.now());

                if (dto != null) {
                        target.setLuminex(bool(dto.luminex()));
                        target.setNucleicAcids(bool(dto.nucleicAcids()));
                        target.setClickIt(bool(dto.clickIt()));
                        target.setEnzymatic(bool(dto.enzymatic()));
                        target.setBridged(bool(dto.bridged()));
                        target.setTrackerSys(bool(dto.trackerSys()));
                        target.setProlongGold(bool(dto.prolongGold()));
                        target.setBioprdictive(bool(dto.bioprdictive()));
                        target.setNone(bool(dto.none()));
                }

                return platformRepository.save(target);
        }

        private void updateRocheRoyaltyChecklist(Request request, List<RtuDetailPageBodyEditDto.RocheRoyaltyChecklistEditItemDto> items, UserEntity user) {
                if (request.getId() == null || items == null) {
                        return;
                }

                List<RocheRoyaltyChklist> existingItems = rocheRoyaltyChklistRepository.findByRequestId(request.getId());
                for (RocheRoyaltyChklist existing : existingItems) {
                        items.stream()
                                .filter(item -> item.id() != null && item.id().equals(existing.getId()))
                                .findFirst()
                                .ifPresent(item -> {
                                        existing.setUpdtUser(user.getLanId());
                                        existing.setUpdtTime(Instant.now());
                                        existing.setTextValue(item.textValue());
                                });
                }

                rocheRoyaltyChklistRepository.saveAll(existingItems);
        }

        private boolean bool(Boolean value) {
                return Boolean.TRUE.equals(value);
        }
}