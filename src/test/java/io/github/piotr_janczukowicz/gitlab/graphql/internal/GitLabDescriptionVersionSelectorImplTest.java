package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDescriptionVersionDiffFilterBuilder;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabDescriptionVersionSelectorImplTest {

    private static final String RESPONSE = "{" + "\"canDelete\":true" + "," + "\"deletePath\":\"x\"" + ","
            + "\"deleted\":true" + "," + "\"description\":\"x\"" + "," + "\"diff\":\"x\"" + "," + "\"diffPath\":\"x\""
            + "," + "\"id\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabDescriptionVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.canDelete());
        values.add(selector.deletePath());
        values.add(selector.deleted());
        values.add(selector.description());
        values.add(selector.diff(GitLabDescriptionVersionDiffFilterBuilder.builder()
                .versionId("x")
                .build()));
        values.add(selector.diffPath());
        values.add(selector.id());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitLabDescriptionVersionSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.diff());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDescriptionVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDescriptionVersionSelectorImpl::new,
                GitLabDescriptionVersionSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", true, "x", "x", "x", "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitLabDescriptionVersionSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDescriptionVersionSelectorImpl::new,
                GitLabDescriptionVersionSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
