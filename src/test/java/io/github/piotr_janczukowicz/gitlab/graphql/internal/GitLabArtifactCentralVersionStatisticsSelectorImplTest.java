package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabArtifactCentralVersionStatisticsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"filesCount\":\"1\"" + "}";

    private static List<Object> readWithArguments(final GitLabArtifactCentralVersionStatisticsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.filesCount());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabArtifactCentralVersionStatisticsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabArtifactCentralVersionStatisticsSelectorImpl::new,
                GitLabArtifactCentralVersionStatisticsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(BigInteger.ONE);
    }
}
