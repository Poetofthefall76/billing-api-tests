package qa.dto.request;

public class UpdateBalanceRequest {
    
    private final Double amount;

    private UpdateBalanceRequest(Builder builder) {
        this.amount = builder.amount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Double getAmount() { return amount; }

    public static class Builder {
        private Double amount;

        public Builder amount(Double amount) {
            this.amount = amount;
            return this;
        }

        public UpdateBalanceRequest build() {
            return new UpdateBalanceRequest(this);
        }
    }
}
