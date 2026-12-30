package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiModelBoundaryBlockedProviderSelectorImplTest {

    private static final String RESPONSE = "{" + "\"provider\":\"x\"" + "," + "\"setBy\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiModelBoundaryBlockedProviderSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.provider());
        values.add(selector.setBy());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiModelBoundaryBlockedProviderSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiModelBoundaryBlockedProviderSelectorImpl::new,
                GitLabAiModelBoundaryBlockedProviderSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
