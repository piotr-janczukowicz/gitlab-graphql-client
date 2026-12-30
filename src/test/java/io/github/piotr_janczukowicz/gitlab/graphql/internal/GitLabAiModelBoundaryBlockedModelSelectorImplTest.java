package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAiModelBoundaryBlockReason;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabAiModelBoundaryBlockedModelSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"baseModel\":\"x\"" + "," + "\"reason\":\"COST\"" + "," + "\"setBy\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabAiModelBoundaryBlockedModelSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.baseModel());
        values.add(selector.reason());
        values.add(selector.setBy());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabAiModelBoundaryBlockedModelSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabAiModelBoundaryBlockedModelSelectorImpl::new,
                GitLabAiModelBoundaryBlockedModelSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitLabAiModelBoundaryBlockReason.COST, "x");
    }
}
