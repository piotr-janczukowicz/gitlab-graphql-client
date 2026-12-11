package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralNpmDistTagSelectorImplTest {

    private static final String RESPONSE = "{" + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"version\":\"x\""
            + "," + "\"versionId\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralNpmDistTagSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.version());
        values.add(selector.versionId());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralNpmDistTagSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralNpmDistTagSelectorImpl::new,
                GitLabArtifactCentralNpmDistTagSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x");
    }
}
