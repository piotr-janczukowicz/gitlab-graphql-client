package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInput(
        @Nullable String clientMutationId,
        String id,
        @Nullable String name,
        @Nullable String accessKeyXid,
        @Nullable String secretAccessKey,
        @Nullable String bucketName,
        @Nullable String awsRegion,
        @Nullable Boolean active) {
    public GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInput {
        requireNonNull(id, "id");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secretAccessKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabAuditEventsInstanceAmazonS3ConfigurationUpdateInput[clientMutationId=" + clientMutationId
                + ", id=" + id + ", name=" + name + ", accessKeyXid=" + accessKeyXid
                + ", secretAccessKey=<redacted>, bucketName=" + bucketName + ", awsRegion=" + awsRegion + ", active="
                + active + "]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("id", id)
                .value("name", name)
                .value("accessKeyXid", accessKeyXid)
                .value("secretAccessKey", secretAccessKey)
                .value("bucketName", bucketName)
                .value("awsRegion", awsRegion)
                .value("active", active)
                .build();
    }
}
