package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiConfigJobRestrictionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"refs\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabCiConfigJobRestrictionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.refs());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiConfigJobRestrictionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiConfigJobRestrictionSelectorImpl::new,
                GitLabCiConfigJobRestrictionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(List.of("x"));
    }
}
