package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabCvssSeverity;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCvssTypeSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"baseScore\":1.5" + "," + "\"overallScore\":1.5" + "," + "\"severity\":\"NONE\"" + ","
                    + "\"vector\":\"x\"" + "," + "\"vendor\":\"x\"" + "," + "\"version\":1.5" + "}";

    private static List<Object> readWithArguments(final GitLabCvssTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.baseScore());
        values.add(selector.overallScore());
        values.add(selector.severity());
        values.add(selector.vector());
        values.add(selector.vendor());
        values.add(selector.version());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabCvssTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitLabCvssTypeSelectorImpl::new, GitLabCvssTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(1.5, 1.5, GitLabCvssSeverity.NONE, "x", "x", 1.5);
    }
}
