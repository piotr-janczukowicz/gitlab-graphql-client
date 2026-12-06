package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAchievementSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserAchievementSelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"achievement\":{\"avatarUrl\": \"x\"}" + ","
            + "\"awardMessage\":\"x\"" + "," + "\"awardMessageHtml\":\"x\"" + ","
            + "\"awardedByUser\":{\"active\": true}" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"id\":\"x\"" + "," + "\"priority\":1" + "," + "\"revokedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"revokedByUser\":{\"active\": true}" + "," + "\"showOnProfile\":true" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabUserAchievementSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.achievement(GitLabAchievementSelector::avatarUrl));
        values.add(selector.awardMessage());
        values.add(selector.awardMessageHtml());
        values.add(selector.awardedByUser(GitLabUserCoreSelector::active));
        values.add(selector.createdAt());
        values.add(selector.id());
        values.add(selector.priority());
        values.add(selector.revokedAt());
        values.add(selector.revokedByUser(GitLabUserCoreSelector::active));
        values.add(selector.showOnProfile());
        values.add(selector.updatedAt());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabUserAchievementSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabUserAchievementSelectorImpl::new,
                GitLabUserAchievementSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        "x",
                        "x",
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        1,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true,
                        true,
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        true);
    }
}
