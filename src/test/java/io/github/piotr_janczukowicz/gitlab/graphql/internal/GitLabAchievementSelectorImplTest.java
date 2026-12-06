package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabNamespaceSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserAchievementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAchievementSelectorImplTest {

    private static final String RESPONSE = "{" + "\"avatarUrl\":\"x\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\""
            + "," + "\"description\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + ","
            + "\"namespace\":{\"achievementsPath\": \"x\"}" + ","
            + "\"uniqueUsers\":{\"nodes\": [{\"active\": true}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"userAchievements\":{\"nodes\": [{\"awardMessage\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitLabAchievementSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.avatarUrl());
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.namespace(GitLabNamespaceSelector::achievementsPath));
        values.add(selector.uniqueUsers(Paging.first(1), GitLabUserCoreSelector::active));
        values.add(selector.updatedAt());
        values.add(selector.userAchievements(Paging.first(1), GitLabUserAchievementSelector::awardMessage));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAchievementSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabAchievementSelectorImpl::new, GitLabAchievementSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        "x",
                        new Connection<>(List.of(true), false, null),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        new Connection<>(List.of("x"), false, null));
    }
}
