package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabRequirementTestReportsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSort;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestReportSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTestReportState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabRequirementSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"author\":{\"active\": true}" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"description\":\"x\"" + ","
            + "\"descriptionHtml\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"iid\":\"x\"" + ","
            + "\"lastTestReportManuallyCreated\":true" + "," + "\"lastTestReportState\":\"PASSED\"" + ","
            + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + "," + "\"state\":\"OPENED\"" + ","
            + "\"testReports\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"title\":\"x\"" + "," + "\"titleHtml\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"userPermissions\":{\"adminRequirement\": true}" + "," + "\"workItemIid\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabRequirementSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.id());
        values.add(selector.iid());
        values.add(selector.lastTestReportManuallyCreated());
        values.add(selector.lastTestReportState());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.state());
        values.add(selector.testReports(
                Paging.first(1),
                GitLabRequirementTestReportsFilterBuilder.builder()
                        .sort(GitLabSort.UPDATED_DESC)
                        .build(),
                GitLabTestReportSelector::createdAt));
        values.add(selector.title());
        values.add(selector.titleHtml());
        values.add(selector.updatedAt());
        values.add(selector.userPermissions(GitLabRequirementPermissionsSelector::adminRequirement));
        values.add(selector.workItemIid());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabRequirementSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.testReports(Paging.first(1), GitLabTestReportSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRequirementSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabRequirementSelectorImpl::new, GitLabRequirementSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        "x",
                        "x",
                        true,
                        GitLabTestReportState.PASSED,
                        1.5,
                        GitLabRequirementState.OPENED,
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabRequirementSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabRequirementSelectorImpl::new, GitLabRequirementSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
