package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSavedViewPermissionsSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSavedViewFilterWarningTypeSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemSort;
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
class GitLabWorkItemSavedViewTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"author\":{\"active\": true}" + "," + "\"description\":\"x\"" + ","
            + "\"displaySettings\":\"text\"" + "," + "\"filterWarnings\":[{\"field\": \"x\"}]" + ","
            + "\"filters\":\"text\"" + "," + "\"id\":\"x\"" + "," + "\"isPrivate\":true" + ","
            + "\"lastUpdatedBy\":{\"active\": true}" + "," + "\"name\":\"x\"" + "," + "\"namespaceId\":\"x\"" + ","
            + "\"private\":true" + "," + "\"shareUrl\":\"x\"" + "," + "\"sort\":\"CLOSED_AT_ASC\"" + ","
            + "\"subscribed\":true" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"userPermissions\":{\"deleteSavedView\": true}" + ","
            + "\"workItems\":{\"nodes\": [{\"archived\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemSavedViewTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.author(GitLabUserCoreSelector::active));
        values.add(selector.description());
        values.add(selector.displaySettings());
        values.add(selector.filterWarnings(GitLabWorkItemSavedViewFilterWarningTypeSelector::field));
        values.add(selector.filters());
        values.add(selector.id());
        values.add(selector.isPrivate());
        values.add(selector.lastUpdatedBy(GitLabUserCoreSelector::active));
        values.add(selector.name());
        values.add(selector.namespaceId());
        values.add(selector.privateValue());
        values.add(selector.shareUrl());
        values.add(selector.sort());
        values.add(selector.subscribed());
        values.add(selector.updatedAt());
        values.add(selector.userPermissions(GitLabSavedViewPermissionsSelector::deleteSavedView));
        values.add(selector.workItems(Paging.first(1), GitLabWorkItemSelector::archived));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemSavedViewTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemSavedViewTypeSelectorImpl::new,
                GitLabWorkItemSavedViewTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        "x",
                        GitLabJson.of("text"),
                        List.of("x"),
                        GitLabJson.of("text"),
                        "x",
                        true,
                        true,
                        "x",
                        "x",
                        true,
                        "x",
                        GitLabWorkItemSort.CLOSED_AT_ASC,
                        true,
                        Instant.parse("2024-05-01T10:15:30Z"),
                        true,
                        new Connection<>(List.of(true), false, null));
    }
}
