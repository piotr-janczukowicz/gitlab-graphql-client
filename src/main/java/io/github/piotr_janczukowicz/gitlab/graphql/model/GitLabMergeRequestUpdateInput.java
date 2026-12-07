package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.Experimental;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitLabMergeRequestUpdateInput(
        @Nullable String clientMutationId,
        String projectPath,
        String iid,
        @Experimental @Nullable Integer lockVersion,
        @Nullable String title,
        @Nullable String targetBranch,
        @Nullable String description,
        @Nullable GitLabMergeRequestNewState state,
        @Nullable OptionalNull<String> timeEstimate,
        @Nullable OptionalNull<Instant> mergeAfter,
        @Experimental @Nullable OptionalNull<Instant> mergeBefore,
        @Nullable Boolean removeSourceBranch,
        @Nullable Boolean overrideRequestedChanges) {
    public GitLabMergeRequestUpdateInput {
        requireNonNull(projectPath, "projectPath");
        requireNonNull(iid, "iid");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("projectPath", projectPath)
                .value("iid", iid)
                .value("lockVersion", lockVersion)
                .value("title", title)
                .value("targetBranch", targetBranch)
                .value("description", description)
                .value("state", state, GitLabMergeRequestNewState::value)
                .clearable("timeEstimate", timeEstimate)
                .clearable("mergeAfter", mergeAfter, Object::toString)
                .clearable("mergeBefore", mergeBefore, Object::toString)
                .value("removeSourceBranch", removeSourceBranch)
                .value("overrideRequestedChanges", overrideRequestedChanges)
                .build();
    }
}
