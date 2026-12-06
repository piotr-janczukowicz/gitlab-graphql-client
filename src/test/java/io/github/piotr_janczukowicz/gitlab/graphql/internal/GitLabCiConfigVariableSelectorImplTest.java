package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiConfigVariableSelectorImplTest {

    private static final String RESPONSE = "{" + "\"description\":\"x\"" + "," + "\"key\":\"x\"" + ","
            + "\"value\":\"x\"" + "," + "\"valueOptions\":[\"x\"]" + "}";

    private static List<Object> readWithArguments(final GitLabCiConfigVariableSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.description());
        values.add(selector.key());
        values.add(selector.value());
        values.add(selector.valueOptions());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCiConfigVariableSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabCiConfigVariableSelectorImpl::new,
                GitLabCiConfigVariableSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", List.of("x"));
    }
}
