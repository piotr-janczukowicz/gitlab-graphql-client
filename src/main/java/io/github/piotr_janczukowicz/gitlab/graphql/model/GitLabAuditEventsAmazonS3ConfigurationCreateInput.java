package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabAuditEventsAmazonS3ConfigurationCreateInput(
        @Nullable String clientMutationId,
        @Nullable String name,
        String groupPath,
        String accessKeyXid,
        String secretAccessKey,
        String bucketName,
        String awsRegion) {
    public GitLabAuditEventsAmazonS3ConfigurationCreateInput {
        requireNonNull(groupPath, "groupPath");
        requireNonNull(accessKeyXid, "accessKeyXid");
        requireNonNull(secretAccessKey, "secretAccessKey");
        requireNonNull(bucketName, "bucketName");
        requireNonNull(awsRegion, "awsRegion");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secretAccessKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabAuditEventsAmazonS3ConfigurationCreateInput[clientMutationId=" + clientMutationId + ", name="
                + name + ", groupPath=" + groupPath + ", accessKeyXid=" + accessKeyXid
                + ", secretAccessKey=<redacted>, bucketName=" + bucketName + ", awsRegion=" + awsRegion + "]";
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("groupPath", groupPath)
                .value("accessKeyXid", accessKeyXid)
                .value("secretAccessKey", secretAccessKey)
                .value("bucketName", bucketName)
                .value("awsRegion", awsRegion)
                .build();
    }
}
