package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerSettingSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabScanProfileTriggerType;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityScanProfileType;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabScanProfileTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"configuration\":\"text\"" + ","
            + "\"createdAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"description\":\"x\"" + ","
            + "\"gitlabRecommended\":true" + "," + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"projectCount\":1"
            + "," + "\"projectCountInNamespace\":1" + "," + "\"scanType\":\"SAST\"" + ","
            + "\"triggerSettings\":[{\"triggerType\": \"DEFAULT_BRANCH_PIPELINE\"}]" + ","
            + "\"triggers\":[\"DEFAULT_BRANCH_PIPELINE\"]" + "," + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitLabScanProfileTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.configuration());
        values.add(selector.createdAt());
        values.add(selector.description());
        values.add(selector.gitlabRecommended());
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.projectCount());
        values.add(selector.projectCountInNamespace());
        values.add(selector.scanType());
        values.add(selector.triggerSettings(GitLabScanProfileTriggerSettingSelector::triggerType));
        values.add(selector.triggers());
        values.add(selector.updatedAt());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabScanProfileTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabScanProfileTypeSelectorImpl::new,
                GitLabScanProfileTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabJson.of("text"),
                        Instant.parse("2024-05-01T10:15:30Z"),
                        "x",
                        true,
                        "x",
                        "x",
                        1,
                        1,
                        GitLabSecurityScanProfileType.SAST,
                        List.of(GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE),
                        List.of(GitLabScanProfileTriggerType.DEFAULT_BRANCH_PIPELINE),
                        Instant.parse("2024-05-01T10:15:30Z"));
    }
}
