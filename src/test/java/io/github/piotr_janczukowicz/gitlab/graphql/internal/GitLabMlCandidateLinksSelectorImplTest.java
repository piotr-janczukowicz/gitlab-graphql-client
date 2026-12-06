package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMlCandidateLinksSelectorImplTest {

    private static final String RESPONSE = "{" + "\"artifactPath\":\"x\"" + "," + "\"showPath\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabMlCandidateLinksSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.artifactPath());
        values.add(selector.showPath());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabMlCandidateLinksSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabMlCandidateLinksSelectorImpl::new,
                GitLabMlCandidateLinksSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
