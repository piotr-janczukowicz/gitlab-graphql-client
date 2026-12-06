package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusCategoryEnum;
import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabWorkItemStatusSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabWorkItemStatusCountSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"count\":\"x\"" + "," + "\"status\":{\"category\": \"TRIAGE\"}" + "}";

    private static List<Object> readWithArguments(final GitLabWorkItemStatusCountSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.status(GitLabWorkItemStatusSelector::category));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabWorkItemStatusCountSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabWorkItemStatusCountSelectorImpl::new,
                GitLabWorkItemStatusCountSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitLabWorkItemStatusCategoryEnum.TRIAGE);
    }
}
