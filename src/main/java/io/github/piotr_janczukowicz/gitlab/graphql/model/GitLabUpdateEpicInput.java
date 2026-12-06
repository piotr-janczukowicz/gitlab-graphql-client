package io.github.piotr_janczukowicz.gitlab.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@Deprecated
public record GitLabUpdateEpicInput(
        @Nullable String clientMutationId,
        String iid,
        String groupPath,
        @Nullable String title,
        @Nullable String description,
        @Nullable Boolean confidential,
        @Nullable String startDateFixed,
        @Nullable String dueDateFixed,
        @Nullable Boolean startDateIsFixed,
        @Nullable Boolean dueDateIsFixed,
        @Nullable List<String> addLabelIds,
        @Nullable List<String> removeLabelIds,
        @Nullable List<String> addLabels,
        @Nullable String color,
        @Nullable GitLabEpicStateEvent stateEvent,
        @Nullable List<String> removeLabels) {
    public GitLabUpdateEpicInput {
        requireNonNull(iid, "iid");
        requireNonNull(groupPath, "groupPath");
        addLabelIds = ListUtils.copy(addLabelIds);
        removeLabelIds = ListUtils.copy(removeLabelIds);
        addLabels = ListUtils.copy(addLabels);
        removeLabels = ListUtils.copy(removeLabels);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("iid", iid)
                .value("groupPath", groupPath)
                .value("title", title)
                .value("description", description)
                .value("confidential", confidential)
                .value("startDateFixed", startDateFixed)
                .value("dueDateFixed", dueDateFixed)
                .value("startDateIsFixed", startDateIsFixed)
                .value("dueDateIsFixed", dueDateIsFixed)
                .value("addLabelIds", addLabelIds)
                .value("removeLabelIds", removeLabelIds)
                .value("addLabels", addLabels)
                .value("color", color)
                .value("stateEvent", stateEvent, GitLabEpicStateEvent::value)
                .value("removeLabels", removeLabels)
                .build();
    }
}
