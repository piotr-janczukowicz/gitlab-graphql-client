package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabJson;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackageHelmDependencyTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"alias\":\"x\"" + "," + "\"condition\":\"x\"" + ","
            + "\"enabled\":true" + "," + "\"importValues\":[\"text\"]" + "," + "\"name\":\"x\"" + ","
            + "\"repository\":\"x\"" + "," + "\"tags\":[\"x\"]" + "," + "\"version\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabPackageHelmDependencyTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.alias());
        values.add(selector.condition());
        values.add(selector.enabled());
        values.add(selector.importValues());
        values.add(selector.name());
        values.add(selector.repository());
        values.add(selector.tags());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPackageHelmDependencyTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPackageHelmDependencyTypeSelectorImpl::new,
                GitLabPackageHelmDependencyTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", true, List.of(GitLabJson.of("text")), "x", "x", List.of("x"), "x");
    }
}
