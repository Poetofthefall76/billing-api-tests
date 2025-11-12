package qa.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PricePlanDto {
    
    private Long id;
    private String name;
    private Long megabytes;
    private Long seconds;
    private Integer sms;
    private Integer price;
    private Integer validityDate;
    private String createdAt;
    private String updatedAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Long getMegabytes() { return megabytes; }
    public void setMegabytes(Long megabytes) { this.megabytes = megabytes; }

    public Long getSeconds() { return seconds; }
    public void setSeconds(Long seconds) { this.seconds = seconds; }

    public Integer getSms() { return sms; }
    public void setSms(Integer sms) { this.sms = sms; }

    public Integer getPrice() { return price; }
    public void setPrice(Integer price) { this.price = price; }

    public Integer getValidityDate() { return validityDate; }
    public void setValidityDate(Integer validityDate) { this.validityDate = validityDate; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}
