package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCommentTemplatePathTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowAgentPresenceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkItemLinkSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDuoWorkflowWorkItemLinkType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabProjectSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabQuickActionCommandSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemDuoWorkflowLinksFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemReferenceFilterBuilder;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetAgentPlanSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemWidgetsFilterBuilder;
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
class GitLabWorkItemSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"agentPresence\":{\"agentCatalogWebPath\": \"x\"}" + ","
            + "\"archived\":true" + "," + "\"author\":{\"active\": true}" + ","
            + "\"availableQuickActions\":[{\"aliases\": [\"x\"]}]" + "," + "\"blockedByCount\":1" + ","
            + "\"blockingCount\":1" + "," + "\"closedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"closedBy\":{\"active\": true}" + "," + "\"commentTemplatesPaths\":[{\"href\": \"x\"}]" + ","
            + "\"confidential\":true" + "," + "\"createNoteEmail\":\"x\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"description\":\"x\"" + ","
            + "\"descriptionHtml\":\"x\"" + ","
            + "\"duoWorkflowLinks\":{\"nodes\": [{\"createdAt\": \"2024-05-01T10:15:30Z\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"duplicatedToWorkItemUrl\":\"x\"" + "," + "\"externalAuthor\":\"x\"" + ","
            + "\"features\":{\"agentPlan\": {\"aiPlanningEnabled\": true}}" + "," + "\"hidden\":true" + ","
            + "\"id\":\"x\"" + "," + "\"iid\":\"x\"" + "," + "\"imported\":true" + "," + "\"lockVersion\":1" + ","
            + "\"movedToId\":\"x\"" + "," + "\"movedToWorkItemUrl\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"namespace\":{\"achievementsPath\": \"x\"}" + "," + "\"project\":{\"actualRepositorySizeLimit\": 1.5}"
            + "," + "\"promotedToEpicUrl\":\"x\"" + "," + "\"reference\":\"x\"" + ","
            + "\"showPlanUpgradePromotion\":true" + "," + "\"state\":\"OPEN\"" + "," + "\"title\":\"x\"" + ","
            + "\"titleHtml\":\"x\"" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"userDiscussionsCount\":1" + "," + "\"userPermissions\":{\"adminParentLink\": true}" + ","
            + "\"webPath\":\"x\"" + "," + "\"webUrl\":\"x\"" + "," + "\"widgets\":[{\"type\": \"AGENT_PLAN\"}]" + ","
            + "\"workItemType\":{\"archived\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.agentPresence(GitLabDuoWorkflowAgentPresenceSelector::agentCatalogWebPath));
        values.add(selector.archived());
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.availableQuickActions(GitLabQuickActionCommandSelector::aliases));
        values.add(selector.blockedByCount());
        values.add(selector.blockingCount());
        values.add(selector.closedAt());
        values.add(selector.closedBy(GitLabUserCoreSelector::active));
        values.add(selector.commentTemplatesPaths(GitLabCommentTemplatePathTypeSelector::href));
        values.add(selector.confidential());
        values.add(selector.createNoteEmail());
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.descriptionHtml());
        values.add(selector.duoWorkflowLinks(
                Paging.first(1),
                GitLabWorkItemDuoWorkflowLinksFilterBuilder.builder()
                        .linkType(GitLabDuoWorkflowWorkItemLinkType.SOURCE)
                        .build(),
                GitLabDuoWorkflowWorkItemLinkSelector::createdAt));
        values.add(selector.duplicatedToWorkItemUrl());
        values.add(selector.externalAuthor());
        values.add(
                selector.features(child -> child.agentPlan(GitLabWorkItemWidgetAgentPlanSelector::aiPlanningEnabled)));
        values.add(selector.hidden());
        values.add(selector.id());
        values.add(selector.iid());
        values.add(selector.imported());
        values.add(selector.lockVersion());
        values.add(selector.movedToId());
        values.add(selector.movedToWorkItemUrl());
        values.add(selector.name());
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.project(GitLabProjectSelector::actualRepositorySizeLimit));
        values.add(selector.promotedToEpicUrl());
        values.add(selector.reference(
                GitLabWorkItemReferenceFilterBuilder.builder().full(true).build()));
        values.add(selector.showPlanUpgradePromotion());
        values.add(selector.state());
        values.add(selector.title());
        values.add(selector.titleHtml());
        values.add(selector.updatedAt());
        values.add(selector.userDiscussionsCount());
        values.add(selector.userPermissions(GitLabWorkItemPermissionsSelector::adminParentLink));
        values.add(selector.webPath());
        values.add(selector.webUrl());
        values.add(selector.widgets(
                GitLabWorkItemWidgetsFilterBuilder.builder()
                        .exceptTypes(List.of(GitLabWorkItemWidgetType.AGENT_PLAN))
                        .onlyTypes(List.of(GitLabWorkItemWidgetType.AGENT_PLAN))
                        .build(),
                GitLabWorkItemWidgetSelector::type));
        values.add(selector.workItemType(GitLabWorkItemTypeSelector::archived));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabWorkItemSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.duoWorkflowLinks(Paging.first(1), GitLabDuoWorkflowWorkItemLinkSelector::createdAt));
        values.add(selector.reference());
        values.add(selector.widgets(GitLabWorkItemWidgetSelector::type));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabWorkItemSelectorImpl::new, GitLabWorkItemSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        true,
                        true,
                        List.of(List.of("x")),
                        1,
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        List.of("x"),
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        "x",
                        true,
                        true,
                        "x",
                        "x",
                        true,
                        1,
                        "x",
                        "x",
                        "x",
                        "x",
                        1.5,
                        "x",
                        "x",
                        true,
                        GitLabWorkItemState.OPEN,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        1,
                        true,
                        "x",
                        "x",
                        List.of(GitLabWorkItemWidgetType.AGENT_PLAN),
                        true);
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabWorkItemSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabWorkItemSelectorImpl::new, GitLabWorkItemSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(Instant.parse(VALUE_2024_05_01_T10_15_30_Z)), false, null),
                        "x",
                        List.of(GitLabWorkItemWidgetType.AGENT_PLAN));
    }
}
