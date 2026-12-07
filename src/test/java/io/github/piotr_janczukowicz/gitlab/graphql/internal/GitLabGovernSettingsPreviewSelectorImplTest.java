package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGovernSettingPreviewSelector;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGovernSettingsPreviewSelectorImplTest {

    private static final String RESPONSE = "{" + "\"error\":\"x\"" + "," + "\"incompletePolicyIds\":[1]" + ","
            + "\"settings\":[{\"actual\": \"text\"}]" + "," + "\"undecidedPolicyIds\":[1]" + "}";

    private static List<Object> readWithArguments(final GitLabGovernSettingsPreviewSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.error());
        values.add(selector.incompletePolicyIds());
        values.add(selector.settings(GitLabGovernSettingPreviewSelector::actual));
        values.add(selector.undecidedPolicyIds());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGovernSettingsPreviewSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGovernSettingsPreviewSelectorImpl::new,
                GitLabGovernSettingsPreviewSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", List.of(1), List.of(GitLabJson.of("text")), List.of(1));
    }
}
