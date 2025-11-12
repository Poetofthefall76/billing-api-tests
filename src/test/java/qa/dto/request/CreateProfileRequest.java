package qa.dto.request;

public class CreateProfileRequest {
    
    private final String msisdn;
    private final Long pricePlanId;
    private final Long userId;

    private CreateProfileRequest(Builder builder) {
        this.msisdn = builder.msisdn;
        this.pricePlanId = builder.pricePlanId;
        this.userId = builder.userId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getMsisdn() { return msisdn; }
    public Long getPricePlanId() { return pricePlanId; }
    public Long getUserId() { return userId; }

    public static class Builder {
        private String msisdn;
        private Long pricePlanId;
        private Long userId;

        public Builder msisdn(String msisdn) {
            this.msisdn = msisdn;
            return this;
        }

        public Builder pricePlanId(Long pricePlanId) {
            this.pricePlanId = pricePlanId;
            return this;
        }

        public Builder userId(Long userId) {
            this.userId = userId;
            return this;
        }

        public CreateProfileRequest build() {
            return new CreateProfileRequest(this);
        }
    }
}
