package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernSettingPreviewPolicySelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernSettingPreviewState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGovernSettingPreviewSelectorImplTest {

    private static final String TEXT = "text";

    private static final String RESPONSE =
            "{" + "\"actual\":\"text\"" + "," + "\"expected\":\"text\"" + "," + "\"messages\":[\"x\"]" + ","
                    + "\"overlapped\":true" + "," + "\"path\":\"x\"" + "," + "\"policies\":[{\"expected\": \"text\"}]"
                    + "," + "\"state\":\"LOCKED\"" + "," + "\"violated\":true" + "}";

    private static List<Object> readWithArguments(final GitLabGovernSettingPreviewSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.actual());
        values.add(selector.expected());
        values.add(selector.messages());
        values.add(selector.overlapped());
        values.add(selector.path());
        values.add(selector.policies(GitLabGovernSettingPreviewPolicySelector::expected));
        values.add(selector.state());
        values.add(selector.violated());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGovernSettingPreviewSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGovernSettingPreviewSelectorImpl::new,
                GitLabGovernSettingPreviewSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabJson.of(TEXT),
                        GitLabJson.of(TEXT),
                        List.of("x"),
                        true,
                        "x",
                        List.of(GitLabJson.of(TEXT)),
                        GitLabGovernSettingPreviewState.LOCKED,
                        true);
    }
}
