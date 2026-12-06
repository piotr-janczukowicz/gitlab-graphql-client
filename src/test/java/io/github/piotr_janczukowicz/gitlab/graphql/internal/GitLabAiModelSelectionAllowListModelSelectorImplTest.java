package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiModelSelectionAllowListModelSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"allowed\":true" + "," + "\"costIndicator\":\"x\"" + "," + "\"currentlyChosenModelForFeature\":true"
                    + "," + "\"modelDescription\":\"x\"" + "," + "\"modelProvider\":\"x\"" + "," + "\"name\":\"x\""
                    + "," + "\"ref\":\"x\"" + "," + "\"requiresPaidCredits\":true" + "}";

    private static List<Object> readWithArguments(final GitLabAiModelSelectionAllowListModelSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowed());
        values.add(selector.costIndicator());
        values.add(selector.currentlyChosenModelForFeature());
        values.add(selector.modelDescription());
        values.add(selector.modelProvider());
        values.add(selector.name());
        values.add(selector.ref());
        values.add(selector.requiresPaidCredits());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiModelSelectionAllowListModelSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiModelSelectionAllowListModelSelectorImpl::new,
                GitLabAiModelSelectionAllowListModelSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", true, "x", "x", "x", "x", true);
    }
}
