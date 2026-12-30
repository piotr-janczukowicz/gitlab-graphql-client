package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernSettingPreviewState;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGovernSettingPreviewPolicySelectorImplTest {

    private static final String RESPONSE = "{" + "\"expected\":\"text\"" + "," + "\"id\":\"x\"" + ","
            + "\"message\":\"x\"" + "," + "\"mode\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"state\":\"LOCKED\"" + ","
            + "\"violated\":true" + "," + "\"webPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabGovernSettingPreviewPolicySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.expected());
        values.add(selector.id());
        values.add(selector.message());
        values.add(selector.mode());
        values.add(selector.name());
        values.add(selector.state());
        values.add(selector.violated());
        values.add(selector.webPath());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGovernSettingPreviewPolicySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGovernSettingPreviewPolicySelectorImpl::new,
                GitLabGovernSettingPreviewPolicySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitLabJson.of("text"), "x", "x", "x", "x", GitLabGovernSettingPreviewState.LOCKED, true, "x");
    }
}
