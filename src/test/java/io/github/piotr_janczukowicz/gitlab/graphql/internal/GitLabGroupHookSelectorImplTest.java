package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupHookWebhookEventFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupHookWebhookEventsFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabTimestampRangeBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookAlertStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookBranchFilterStrategy;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookCustomHeaderSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookEventSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWebhookUrlVariableSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupHookSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"alertStatus\":\"EXECUTABLE\"" + ","
            + "\"branchFilterStrategy\":\"WILDCARD\"" + "," + "\"confidentialIssuesEvents\":true" + ","
            + "\"confidentialNoteEvents\":true" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"customHeaders\":[{\"key\": \"x\"}]" + "," + "\"customWebhookTemplate\":\"x\"" + ","
            + "\"deploymentEvents\":true" + "," + "\"description\":\"x\"" + ","
            + "\"disabledUntil\":\"2024-05-01T10:15:30Z\"" + "," + "\"emojiEvents\":true" + ","
            + "\"enableSslVerification\":true" + "," + "\"featureFlagEvents\":true" + "," + "\"id\":\"x\"" + ","
            + "\"issuesEvents\":true" + "," + "\"jobEvents\":true" + "," + "\"memberEvents\":true" + ","
            + "\"mergeRequestsEvents\":true" + "," + "\"milestoneEvents\":true" + "," + "\"name\":\"x\"" + ","
            + "\"noteEvents\":true" + "," + "\"pipelineEvents\":true" + "," + "\"projectEvents\":true" + ","
            + "\"pushEvents\":true" + "," + "\"pushEventsBranchFilter\":\"x\"" + "," + "\"releasesEvents\":true" + ","
            + "\"resourceAccessTokenEvents\":true" + "," + "\"signingTokenPresent\":true" + ","
            + "\"subgroupEvents\":true" + "," + "\"tagPushEvents\":true" + "," + "\"tokenPresent\":true" + ","
            + "\"url\":\"x\"" + "," + "\"urlVariables\":[{\"key\": \"x\"}]" + "," + "\"vulnerabilityEvents\":true" + ","
            + "\"webhookEvent\":{\"createdAt\": \"2024-05-01T10:15:30Z\"}" + ","
            + "\"webhookEvents\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"wikiPageEvents\":true" + "}";

    private static List<Object> readWithArguments(final GitLabGroupHookSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.alertStatus());
        values.add(selector.branchFilterStrategy());
        values.add(selector.confidentialIssuesEvents());
        values.add(selector.confidentialNoteEvents());
        values.add(selector.createdAt());
        values.add(selector.customHeaders(GitLabWebhookCustomHeaderSelector::key));
        values.add(selector.customWebhookTemplate());
        values.add(selector.deploymentEvents());
        values.add(selector.description());
        values.add(selector.disabledUntil());
        values.add(selector.emojiEvents());
        values.add(selector.enableSslVerification());
        values.add(selector.featureFlagEvents());
        values.add(selector.id());
        values.add(selector.issuesEvents());
        values.add(selector.jobEvents());
        values.add(selector.memberEvents());
        values.add(selector.mergeRequestsEvents());
        values.add(selector.milestoneEvents());
        values.add(selector.name());
        values.add(selector.noteEvents());
        values.add(selector.pipelineEvents());
        values.add(selector.projectEvents());
        values.add(selector.pushEvents());
        values.add(selector.pushEventsBranchFilter());
        values.add(selector.releasesEvents());
        values.add(selector.resourceAccessTokenEvents());
        values.add(selector.signingTokenPresent());
        values.add(selector.subgroupEvents());
        values.add(selector.tagPushEvents());
        values.add(selector.tokenPresent());
        values.add(selector.url());
        values.add(selector.urlVariables(GitLabWebhookUrlVariableSelector::key));
        values.add(selector.vulnerabilityEvents());
        values.add(selector.webhookEvent(
                "x",
                GitLabGroupHookWebhookEventFilterBuilder.builder()
                        .timestampRange(GitLabTimestampRangeBuilder.builder()
                                .start(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                                .end(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                                .build())
                        .build(),
                GitLabWebhookEventSelector::createdAt));
        values.add(selector.webhookEvents(
                Paging.first(1),
                GitLabGroupHookWebhookEventsFilterBuilder.builder()
                        .timestampRange(GitLabTimestampRangeBuilder.builder()
                                .start(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                                .end(Instant.parse(VALUE_2024_05_01_T10_15_30_Z))
                                .build())
                        .build(),
                GitLabWebhookEventSelector::createdAt));
        values.add(selector.wikiPageEvents());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabGroupHookSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.webhookEvent("x", GitLabWebhookEventSelector::createdAt));
        values.add(selector.webhookEvents(Paging.first(1), GitLabWebhookEventSelector::createdAt));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGroupHookSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabGroupHookSelectorImpl::new, GitLabGroupHookSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabWebhookAlertStatus.EXECUTABLE,
                        GitLabWebhookBranchFilterStrategy.WILDCARD,
                        true,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        List.of("x"),
                        "x",
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        true,
                        true,
                        "x",
                        true,
                        true,
                        true,
                        true,
                        true,
                        "x",
                        true,
                        true,
                        true,
                        true,
                        "x",
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        "x",
                        List.of("x"),
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabGroupHookSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabGroupHookSelectorImpl::new, GitLabGroupHookSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null));
    }
}
