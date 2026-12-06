package io.github.piotr_janczukowicz.gitlab.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.LocalDate;

@Generated
public final class GitLabFindingDueDatesSetInputBuilder {

    private String findingUuid;
    private OptionalNull<LocalDate> dueDate;

    private GitLabFindingDueDatesSetInputBuilder() {}

    public static GitLabFindingDueDatesSetInputBuilder builder() {
        return new GitLabFindingDueDatesSetInputBuilder();
    }

    public static GitLabFindingDueDatesSetInputBuilder builder(final GitLabFindingDueDatesSetInput from) {
        return new GitLabFindingDueDatesSetInputBuilder()
                .findingUuid(from.findingUuid())
                .dueDate(from.dueDate());
    }

    public GitLabFindingDueDatesSetInputBuilder findingUuid(final String findingUuid) {
        this.findingUuid = findingUuid;
        return this;
    }

    public GitLabFindingDueDatesSetInputBuilder dueDate(final OptionalNull<LocalDate> dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabFindingDueDatesSetInput build() {
        return new GitLabFindingDueDatesSetInput(findingUuid, dueDate);
    }
}
