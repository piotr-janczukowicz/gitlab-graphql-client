package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerAccessLevel;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerJobExecutionStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerStatus;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCiRunnerUpgradeStatus;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiRunnerManagerSelectorImplTest {

    private static final String RESPONSE = "{" + "\"architectureName\":\"x\"" + ","
            + "\"contactedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"executorName\":\"x\"" + "," + "\"id\":\"x\"" + "," + "\"ipAddress\":\"x\"" + ","
            + "\"jobExecutionStatus\":\"IDLE\"" + "," + "\"platformName\":\"x\"" + "," + "\"revision\":\"x\"" + ","
            + "\"runner\":{\"accessLevel\": \"NOT_PROTECTED\"}" + "," + "\"status\":\"ONLINE\"" + ","
            + "\"systemId\":\"x\"" + "," + "\"upgradeStatus\":\"INVALID\"" + "," + "\"version\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabCiRunnerManagerSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.architectureName());
        values.add(selector.contactedAt());
        values.add(selector.createdAt());
        values.add(selector.executorName());
        values.add(selector.id());
        values.add(selector.ipAddress());
        values.add(selector.jobExecutionStatus());
        values.add(selector.platformName());
        values.add(selector.revision());
        values.add(selector.runner(GitLabCiRunnerSelector::accessLevel));
        values.add(selector.status());
        values.add(selector.systemId());
        values.add(selector.upgradeStatus());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiRunnerManagerSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiRunnerManagerSelectorImpl::new,
                GitLabCiRunnerManagerSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x",
                        Instant.parse("2024-05-01T10:15:30Z"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        "x",
                        "x",
                        GitLabCiRunnerJobExecutionStatus.IDLE,
                        "x",
                        "x",
                        GitLabCiRunnerAccessLevel.NOT_PROTECTED,
                        GitLabCiRunnerStatus.ONLINE,
                        "x",
                        GitLabCiRunnerUpgradeStatus.INVALID,
                        "x");
    }
}
