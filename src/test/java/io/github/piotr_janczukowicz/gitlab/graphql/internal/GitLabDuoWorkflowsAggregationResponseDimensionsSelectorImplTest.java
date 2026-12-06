package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsModelHosting;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowsModelMetadataSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDuoWorkflowsAggregationResponseDimensionsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"createdAt\":\"2024-05-01\"" + "," + "\"dropReason\":\"x\"" + ","
            + "\"group\":{\"achievementsPath\": \"x\"}" + "," + "\"model\":{\"hosting\": \"GITLAB\"}" + ","
            + "\"modelUsed\":\"x\"" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}" + ","
            + "\"sourceType\":\"x\"" + "," + "\"status\":\"x\"" + "," + "\"user\":{\"active\": true}" + ","
            + "\"userTier\":\"x\"" + "," + "\"workflowDefinition\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitLabDuoWorkflowsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt(GitLabDuoWorkflowsAggregationResponseDimensionsCreatedAtFilterBuilder.builder()
                .granularity("x")
                .origin(Instant.parse("2024-05-01T10:15:30Z"))
                .build()));
        values.add(selector.dropReason());
        values.add(selector.group(
                GitLabDuoWorkflowsAggregationResponseDimensionsGroupFilterBuilder.builder()
                        .depth(1)
                        .build(),
                GitLabGroupSelector::achievementsPath));
        values.add(selector.model(GitLabDuoWorkflowsModelMetadataSelector::hosting));
        values.add(selector.modelUsed());
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.sourceType());
        values.add(selector.status());
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.userTier(GitLabDuoWorkflowsAggregationResponseDimensionsUserTierFilterBuilder.builder()
                .thresholds(List.of(1))
                .build()));
        values.add(selector.workflowDefinition());
        return values;
    }

    private static List<Object> readWithoutArguments(
            final GitLabDuoWorkflowsAggregationResponseDimensionsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.createdAt());
        values.add(selector.group(GitLabGroupSelector::achievementsPath));
        values.add(selector.userTier());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowsAggregationResponseDimensionsSelectorImpl::new,
                GitLabDuoWorkflowsAggregationResponseDimensionsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        LocalDate.of(2024, 5, 1),
                        "x",
                        "x",
                        GitLabDuoWorkflowsModelHosting.GITLAB,
                        "x",
                        1.5,
                        "x",
                        "x",
                        true,
                        "x",
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDuoWorkflowsAggregationResponseDimensionsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDuoWorkflowsAggregationResponseDimensionsSelectorImpl::new,
                GitLabDuoWorkflowsAggregationResponseDimensionsSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(LocalDate.of(2024, 5, 1), "x", "x");
    }
}
