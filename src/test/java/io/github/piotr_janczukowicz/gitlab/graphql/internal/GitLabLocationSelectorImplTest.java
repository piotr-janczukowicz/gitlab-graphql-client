package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabAncestorTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabLocationSelectorImplTest {

    private static final String RESPONSE = "{" + "\"ancestors\":[{\"name\": \"x\"}]" + "," + "\"blobPath\":\"x\"" + ","
            + "\"path\":\"x\"" + "," + "\"topLevel\":true" + "}";

    private static List<Object> readWithArguments(final GitLabLocationSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.ancestors(GitLabAncestorTypeSelector::name));
        values.add(selector.blobPath());
        values.add(selector.path());
        values.add(selector.topLevel());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabLocationSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabLocationSelectorImpl::new, GitLabLocationSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"), "x", "x", true);
    }
}
