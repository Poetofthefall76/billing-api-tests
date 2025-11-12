package qa.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class CounterResponse {
    
    private Long id;
    private Boolean state;
    private Long megabyteCount;
    private Long secondsCount;
    private Integer smsCount;
    private String startDate;
    private String endDate;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Boolean getState() { return state; }
    public void setState(Boolean state) { this.state = state; }

    public Long getMegabyteCount() { return megabyteCount; }
    public void setMegabyteCount(Long megabyteCount) { this.megabyteCount = megabyteCount; }

    public Long getSecondsCount() { return secondsCount; }
    public void setSecondsCount(Long secondsCount) { this.secondsCount = secondsCount; }

    public Integer getSmsCount() { return smsCount; }
    public void setSmsCount(Integer smsCount) { this.smsCount = smsCount; }

    public String getStartDate() { return startDate; }
    public void setStartDate(String startDate) { this.startDate = startDate; }

    public String getEndDate() { return endDate; }
    public void setEndDate(String endDate) { this.endDate = endDate; }
}
