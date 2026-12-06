package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastProfileCadenceUnit;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDastProfileCadenceSelectorImplTest {

    private static final String RESPONSE = "{" + "\"duration\":1" + "," + "\"unit\":\"DAY\"" + "}";

    private static List<Object> readWithArguments(final GitLabDastProfileCadenceSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.duration());
        values.add(selector.unit());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDastProfileCadenceSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDastProfileCadenceSelectorImpl::new,
                GitLabDastProfileCadenceSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, GitLabDastProfileCadenceUnit.DAY);
    }
}
