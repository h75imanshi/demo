package demo.src.main.java.com.prgi.Service;


import demo.src.main.java.com.prgi.model.Registration;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service

class RegistrationService {

    // Dependency Injection of the Repository
    private final demo.src.main.java.com.prgi.Service.RegistrationRepository repo;

    // Constructor Injection (Preferred method for injecting dependencies)
    public RegistrationService(RegistrationRepository repo) {
        this.repo = repo;
    }

    public RegistrationDto createNewRegistration(RegistrationDto dto) {
        // 1. Convert DTO to Entity for persistence
        Registration application = convertToEntity(dto);

        // 2. Set initial status and timestamps
        application.setStatus("PENDING_VERIFICATION");
        application.setDateSubmitted(LocalDateTime.now());
        application.setLastUpdated(LocalDateTime.now());

        // 3. Save the new application record to the database
        Registration savedApplication = repo.save(application);

        // 4. Convert saved Entity back to DTO and return
        return convertToDto(savedApplication);
    }


    public RegistrationDto updateRegistrationStatus(Long id, String newStatus) {
        // 1. Find the existing application or throw an exception
        Registration application;
        application = (Registration) repo.findById(id)
                .orElseThrow(() -> new demo.src.main.java.com.prgi.Service.ResourceNotFoundException("Application not found with ID: " + id));

        // 2. Apply business rule: only allow status change if current status is not final
        if (application.getStatus().equals("REJECTED") || application.getStatus().equals("APPROVED")) {
            throw new IllegalStateException("Cannot change status of a finalized application.");
        }

        // 3. Update fields
        application.setStatus(newStatus.toUpperCase());
        application.setLastUpdated(LocalDateTime.now());

        // 4. Save and return updated DTO
        Registration updatedApplication = repo.save(application);
        return convertToDto(updatedApplication);
    }


    public boolean checkTitleAvailability(String title) {

    }

    // --- Helper Methods (Often placed in a separate DTO converter utility in large apps) ---

    private Registration convertToEntity(RegistrationDto dto) {

        Registration entity = new Registration();

        entity.setTitleName(dto.getTitleName());
        entity.setOwnerName(dto.getOwnerName());
        entity.setLanguage(dto. getClass());
        entity.setPeriodicity(dto.getPeriodicity());
        return entity;
    }

    private demo.src.main.java.com.prgi.Service.RegistrationDto convertToDto(Registration entity) {
        // In a real application, you'd use a tool like ModelMapper or MapStruct for this
        RegistrationDto dto = new RegistrationDto() {
            @Override
            public String getPeriodicity() {
                return "";
            }

            @Override
            public String getOwnerName() {
                return "";
            }

            @Override
            public String getTitleName() {
                return "";
            }
        };
        dto.setApplicationId(entity.getApplicationId());
        dto.setTitleName(entity.getTitleName());
        dto.setOwnerName(entity.getOwnerName());
        dto.setStatus(entity.getStatus());
        return dto;
    }
}