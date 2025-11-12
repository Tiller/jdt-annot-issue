package test;

public record Record(
        Patch<@Valid String> tracking,

        Patch<String> rma,

        Patch<@ValidUrlTemplate(value = UrlValidationType.AA, message = "{}") String> labelUrl) {
    // getter needed to avoid a reflexion error during the validation of tracking.trackingUrl. ("tracking.trackingUrl cannot be found")
    public String getTracking() {
        return null;
    }
}
