package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralListCountSelectorImplTest {

    private static final String RESPONSE = "{" + "\"count\":1" + "," + "\"hasMore\":true" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralListCountSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.count());
        values.add(selector.hasMore());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralListCountSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralListCountSelectorImpl::new,
                GitLabArtifactCentralListCountSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1, true);
    }
}
