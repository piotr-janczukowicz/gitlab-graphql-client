package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabOrbitIndexingPhase;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitIndexingDomainSelectorImplTest {

    private static final String RESPONSE = "{" + "\"name\":\"x\"" + "," + "\"phase\":\"NOT_STARTED\"" + "}";

    private static List<Object> readWithArguments(final GitLabOrbitIndexingDomainSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.name());
        values.add(selector.phase());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrbitIndexingDomainSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrbitIndexingDomainSelectorImpl::new,
                GitLabOrbitIndexingDomainSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", GitLabOrbitIndexingPhase.NOT_STARTED);
    }
}
