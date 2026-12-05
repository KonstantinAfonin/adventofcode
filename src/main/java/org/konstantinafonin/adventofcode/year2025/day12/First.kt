package org.konstantinafonin.adventofcode.year2025.day12

fun main() {
    
//    val input = Input.getInput("test_input.txt")
//    
//    val horseshoe = setOf(Coordinate(0, 0), Coordinate(0, 1), Coordinate(0, 2), Coordinate(1, 0), Coordinate(2, 0), Coordinate(2, 1), Coordinate(2, 2))
//
//    println(horseshoe.toNiceString())
//
//    var allPossibleCombinationsOfN = mutableSetOf<Shape>()
//    allPossibleCombinationsOfN.add(horseshoe)
//
//    for (i in 0 .. 0) {
//
//        val newCombinations = mutableSetOf<Shape>()
//
//        for (position in allPossibleCombinationsOfN) {
//            val allLocalCombinations = position.allCombinationsWithAdjacent(horseshoe)
//
//            for (localCombination in allLocalCombinations) {
//                if (!allPossibleCombinationsOfN.contains(localCombination)) {
//                    newCombinations.add(localCombination)
//                }
//            }
//        }
//
//        allPossibleCombinationsOfN = newCombinations
//
//        println(allPossibleCombinationsOfN.size)
//    }
//
//    for (combination in allPossibleCombinationsOfN) {
//        println(combination.toNiceString())
//    }
    
    var result = 0
    
    val input = Input.getInput("input_first.txt")
    
    for (christmasEve in input.second) {
        val areaSquare = christmasEve.areaHeight * christmasEve.areaWidth
        
        
        val totalPresentsArea = christmasEve.presentsWishes.entries.fold(0) { acc, presentsWish -> acc + input.first[presentsWish.key]!!.size * presentsWish.value }
        val lazySquare = christmasEve.presentsWishes.entries.fold(0) { acc, presentsWish -> acc + 9 * presentsWish.value }

        val difference = areaSquare - totalPresentsArea
        val lazyDifference = areaSquare - lazySquare
        
        if (difference > 0 && lazyDifference < 0) {
            println("ALARM!!!")
        }
        
        if (difference > 0) {
            result ++
        }
        
        println("result: $areaSquare - $totalPresentsArea (area of ${christmasEve.presentsWishes}) which is $difference, and lazy difference is $lazyDifference}" )
    }

    println(result)
    
}

fun Shape.allCombinationsWithAdjacent(that: Shape): Set<Shape> {
    val result = mutableSetOf<Shape>()
    
    val perimeter = this.perimeter()
    
    for (coordinateOnPerimeter in perimeter) {
        for (coordinateOnThat in that) {
            val combinationResult = that.tryAttachWithoutIntersection(this, coordinateOnThat, coordinateOnPerimeter)
            
            if (combinationResult != null && !result.containsAnyPositionOf(combinationResult)) {
                result.add(combinationResult)
            }
        }
    }
    
    return result
}

fun Set<Shape>.containsAnyPositionOf(shape: Shape): Boolean { 
    return this.intersect(shape.getAllPositions()).isNotEmpty()
}