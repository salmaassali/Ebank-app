package ma.enset.ebank.creditservice.dto;

public record DecisionRequest(boolean accepted, String reason) {
}