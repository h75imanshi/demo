package demo.src.main.java.com.prgi.Service;

public interface RegistrationDto {
    String getPeriodicity();

    String getOwnerName();

    String getTitleName();

    void setApplicationId(Long applicationId);

    void setTitleName(String titleName);

    void setOwnerName(String ownerName);

    void setStatus(String status);
}
