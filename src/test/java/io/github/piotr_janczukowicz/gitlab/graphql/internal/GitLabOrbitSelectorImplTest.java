package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabBaseGroupsResolverNegatedParamsBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessReason;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitAccessSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitMemberGroupsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitQueryTemplateSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitSchemaEdgeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitServiceState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitServiceStatusSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabVisibilityLevelsEnum;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitSelectorImplTest {

    private static final String RESPONSE = "{" + "\"access\":{\"reason\": \"FREE_PLAN\"}" + ","
            + "\"excludedGroups\":{\"nodes\": [{\"achievementsPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"groups\":{\"nodes\": [{\"achievementsPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"memberGroups\":{\"nodes\": [{\"achievementsPath\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"queryTemplates\":[{\"description\": \"x\"}]" + ","
            + "\"schema\":{\"edges\": {\"nodes\": [{\"description\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}}"
            + "," + "\"serviceStatus\":{\"state\": \"HEALTHY\"}" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.access(GitLabOrbitAccessSelector::reason));
        values.add(selector.excludedGroups(Paging.first(1), GitLabGroupSelector::achievementsPath));
        values.add(selector.groups(
                Paging.first(1),
                GitLabOrbitGroupsFilterBuilder.builder()
                        .ids(List.of("x"))
                        .not(GitLabBaseGroupsResolverNegatedParamsBuilder.builder()
                                .build())
                        .topLevelOnly(true)
                        .ownedOnly(true)
                        .search("x")
                        .sort("x")
                        .parentPath("x")
                        .includeSubgroups(true)
                        .visibilityLevel(GitLabVisibilityLevelsEnum.PRIVATE)
                        .allAvailable(true)
                        .markedForDeletionOn(LocalDate.of(2024, 5, 1))
                        .active(true)
                        .aimedForDeletion(true)
                        .enabled(true)
                        .build(),
                GitLabGroupSelector::achievementsPath));
        values.add(selector.memberGroups(
                Paging.first(1),
                GitLabOrbitMemberGroupsFilterBuilder.builder()
                        .enabled(true)
                        .search("x")
                        .build(),
                GitLabGroupSelector::achievementsPath));
        values.add(selector.queryTemplates(GitLabOrbitQueryTemplateSelector::description));
        values.add(selector.schema(child -> child.edges(Paging.first(1), GitLabOrbitSchemaEdgeSelector::description)));
        values.add(selector.serviceStatus(GitLabOrbitServiceStatusSelector::state));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabOrbitSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.groups(Paging.first(1), GitLabGroupSelector::achievementsPath));
        values.add(selector.memberGroups(Paging.first(1), GitLabGroupSelector::achievementsPath));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabOrbitSelectorImpl::new, GitLabOrbitSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabOrbitAccessReason.FREE_PLAN,
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        List.of("x"),
                        new Connection<>(List.of("x"), false, null),
                        GitLabOrbitServiceState.HEALTHY);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabOrbitSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabOrbitSelectorImpl::new, GitLabOrbitSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of("x"), false, null), new Connection<>(List.of("x"), false, null));
    }
}
