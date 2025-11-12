package test;

import test.Schema.RequiredMode;

import java.util.Map;

@GroupSequence({ Broken.class })
public record Broken(

        @Schema(description = "str", requiredMode = RequiredMode.NOT_REQUIRED) @JsonProperty("str") @ValidExternalAccountId String externalAccountId,

        @Schema(description = "str", requiredMode = RequiredMode.REQUIRED) @JsonProperty("str") @ValidProductId String productId,

        @Schema(description = "str", requiredMode = RequiredMode.REQUIRED) @JsonProperty("str") @Valid @NotNull Broken.UpsertEnvironmentDto environment,

        @Schema(description = """
            str""", requiredMode = RequiredMode.NOT_REQUIRED) @JsonProperty("str") Map<String, String> metadata) {
    public record UpsertEnvironmentDto(

            @Schema(description = "str", requiredMode = RequiredMode.REQUIRED) @JsonProperty("str") @NotNull String id,

            @Schema(description = "str", requiredMode = RequiredMode.REQUIRED) @JsonProperty("str") @URL(regexp = "str") @NotBlank String url) {

    }
}
