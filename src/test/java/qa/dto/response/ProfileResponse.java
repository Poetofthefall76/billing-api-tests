package qa.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfileResponse {
    
    private Long id;
    private String msisdn;
    private Boolean available;
    private UserDto user;
    private PricePlanDto pricePlan;
    private BalanceResponse balance;
    private CounterResponse counter;
    private String createdAt;
    private String updatedAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMsisdn() { return msisdn; }
    public void setMsisdn(String msisdn) { this.msisdn = msisdn; }

    public Boolean getAvailable() { return available; }
    public void setAvailable(Boolean available) { this.available = available; }

    public UserDto getUser() { return user; }
    public void setUser(UserDto user) { this.user = user; }

    public PricePlanDto getPricePlan() { return pricePlan; }
    public void setPricePlan(PricePlanDto pricePlan) { this.pricePlan = pricePlan; }

    public BalanceResponse getBalance() { return balance; }
    public void setBalance(BalanceResponse balance) { this.balance = balance; }

    public CounterResponse getCounter() { return counter; }
    public void setCounter(CounterResponse counter) { this.counter = counter; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public String getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }
}
