package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabRepositoryLanguageSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"color\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"share\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabRepositoryLanguageSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.color());
        values.add(selector.name());
        values.add(selector.share());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabRepositoryLanguageSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabRepositoryLanguageSelectorImpl::new,
                GitLabRepositoryLanguageSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", 1.5);
    }
}
