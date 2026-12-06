package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAchievementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserAchievementSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserAchievementCountSelectorImplTest {

    private static final String RESPONSE = "{" + "\"achievement\":{\"avatarUrl\": \"x\"}" + "," + "\"count\":1" + ","
            + "\"firstAwardedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"latestUserAchievement\":{\"awardMessage\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitLabUserAchievementCountSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.achievement(GitLabAchievementSelector::avatarUrl));
        values.add(selector.count());
        values.add(selector.firstAwardedAt());
        values.add(selector.latestUserAchievement(GitLabUserAchievementSelector::awardMessage));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserAchievementCountSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUserAchievementCountSelectorImpl::new,
                GitLabUserAchievementCountSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", 1, Instant.parse("2024-05-01T10:15:30Z"), "x");
    }
}
