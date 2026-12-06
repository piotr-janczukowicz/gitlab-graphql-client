package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAccessLevelSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabPendingGroupMemberSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserMergeRequestInteractionSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPendingMemberInterfaceSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"accessLevel\":{\"humanAccess\": \"x\"}" + "," + "\"approved\":true"
            + "," + "\"avatarUrl\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"createdBy\":{\"active\": true}" + "," + "\"email\":\"x\"" + ","
            + "\"expiresAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + "," + "\"invited\":true" + ","
            + "\"mergeRequestInteraction\":{\"approved\": true}" + "," + "\"name\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"user\":{\"active\": true}" + ","
            + "\"username\":\"x\"" + "," + "\"webUrl\":\"x\"" + "," + "\"__typename\":\"PendingGroupMember\"" + "}";

    private static List<Object> readWithArguments(final GitLabPendingMemberInterfaceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.accessLevel(GitLabAccessLevelSelector::humanAccess));
        values.add(selector.approved());
        values.add(selector.avatarUrl());
        values.add(selector.createdAt());
        values.add(selector.createdBy(GitLabUserCoreSelector::active));
        values.add(selector.email());
        values.add(selector.expiresAt());
        values.add(selector.id());
        values.add(selector.invited());
        values.add(selector.mergeRequestInteraction("x", GitLabUserMergeRequestInteractionSelector::approved));
        values.add(selector.name());
        values.add(selector.updatedAt());
        values.add(selector.user(GitLabUserCoreSelector::active));
        values.add(selector.username());
        values.add(selector.webUrl());
        values.add(selector.on(GitLabPendingGroupMemberSelector.class, GitLabPendingGroupMemberSelector::approved));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPendingMemberInterfaceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPendingMemberInterfaceSelectorImpl::new,
                GitLabPendingMemberInterfaceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        true,
                        true,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        "x",
                        "x",
                        true);
    }
}
